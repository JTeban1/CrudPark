package com.java.util;

import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.awt.print.PageFormat;
import java.awt.print.Paper;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

import javax.swing.JOptionPane;

import com.java.model.Operator;
import com.java.model.Ticket;

/**
 * Utility class for printing entry tickets.
 * Handles thermal printer configuration and ticket layout.
 * Prints the following information:
 * - Folio number
 * - License plate
 * - Entry date and time
 * - Operator name
 * - Entry type (Member/Guest)
 * - QR Code
 */
public class TicketPrinter {
    
    private static final int THERMAL_PRINTER_WIDTH = 165;  // 58mm in points
    private static final int THERMAL_PRINTER_HEIGHT = 842; // A4 height as max
    private static final int MARGIN = 5;
    private static final String COMPANY_NAME = "CRUDPARK";
    private static final String ENTRY_TICKET_TITLE = "ENTRY TICKET";
    
    /**
     * Print an entry ticket showing all required information
     *
     * @param ticket The ticket to print
     * @param operator The operator who created the ticket
     */
    public static void printEntryTicket(Ticket ticket, Operator operator) {
        PrinterJob printerJob = PrinterJob.getPrinterJob();
        
        // Configure page format for thermal printer
        PageFormat pageFormat = printerJob.defaultPage();
        Paper paper = pageFormat.getPaper();
        paper.setSize(THERMAL_PRINTER_WIDTH, THERMAL_PRINTER_HEIGHT);
        paper.setImageableArea(MARGIN, MARGIN, 
                             THERMAL_PRINTER_WIDTH - 2 * MARGIN, 
                             THERMAL_PRINTER_HEIGHT - 2 * MARGIN);
        pageFormat.setPaper(paper);
        
        // Set printable content
        printerJob.setPrintable(new EntryTicketPrintable(ticket, operator), pageFormat);
        
        // Show print dialog
        if (printerJob.printDialog()) {
            try {
                printerJob.print();
                JOptionPane.showMessageDialog(null,
                    "Ticket sent to printer successfully!",
                    "Print Successful",
                    JOptionPane.INFORMATION_MESSAGE);
            } catch (PrinterException ex) {
                JOptionPane.showMessageDialog(null,
                    "Error printing ticket: " + ex.getMessage(),
                    "Print Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * Printable class for entry tickets
     */
    private static class EntryTicketPrintable implements Printable {
        private final Ticket ticket;
        private final Operator operator;
        
        public EntryTicketPrintable(Ticket ticket, Operator operator) {
            this.ticket = ticket;
            this.operator = operator;
        }
        
        @Override
        public int print(Graphics graphics, PageFormat pageFormat, int pageIndex) throws PrinterException {
            if (pageIndex > 0) {
                return NO_SUCH_PAGE;
            }
            
            Graphics2D g2d = (Graphics2D) graphics;
            g2d.translate(pageFormat.getImageableX(), pageFormat.getImageableY());
            
            // Configure fonts for thermal printer
            Font titleFont = new Font("Monospaced", Font.BOLD, 10);
            Font headerFont = new Font("Monospaced", Font.BOLD, 8);
            Font normalFont = new Font("Monospaced", Font.PLAIN, 7);
            Font boldFont = new Font("Monospaced", Font.BOLD, 7);
            Font smallFont = new Font("Monospaced", Font.PLAIN, 6);
            
            int y = 10;
            int leftMargin = MARGIN;
            int lineHeight = 12;
            int availableWidth = (int) pageFormat.getImageableWidth();
            
            // Title - centered
            g2d.setFont(titleFont);
            FontMetrics fm = g2d.getFontMetrics();
            int titleX = leftMargin + (availableWidth - fm.stringWidth(COMPANY_NAME)) / 2;
            g2d.drawString(COMPANY_NAME, titleX, y);
            y += 15;
            
            // Subtitle - centered
            g2d.setFont(headerFont);
            fm = g2d.getFontMetrics();
            int subtitleX = leftMargin + (availableWidth - fm.stringWidth(ENTRY_TICKET_TITLE)) / 2;
            g2d.drawString(ENTRY_TICKET_TITLE, subtitleX, y);
            y += 12;
            
            // Separator line
            g2d.drawLine(leftMargin, y, leftMargin + availableWidth, y);
            y += 10;
            
            // Ticket information
            g2d.setFont(normalFont);
            
            // Folio
            g2d.drawString("Folio: " + ticket.getFolio(), leftMargin, y);
            y += lineHeight;
            
            // License plate - bold
            g2d.setFont(boldFont);
            g2d.drawString("License Plate: " + ticket.getLicensePlate(), leftMargin, y);
            y += lineHeight;
            
            // Entry date and time
            g2d.setFont(normalFont);
            g2d.drawString("Entry Date/Time:", leftMargin, y);
            y += lineHeight;
            
            String formattedEntryTime = formatLocalDateTime(ticket.getEntryDateTime());
            g2d.drawString(formattedEntryTime, leftMargin, y);
            y += lineHeight + 5;
            
            // Operator name
            g2d.drawString("Operator: " + (operator != null ? operator.getFullName() : "N/A"), leftMargin, y);
            y += lineHeight;
            
            // Entry type (Member/Guest)
            String entryType = ticket.getEntryType() == 0 ? "Member" : "Guest";
            g2d.drawString("Type: " + entryType, leftMargin, y);
            y += lineHeight;
            
            // Vehicle type
            String vehicleType = getVehicleTypeLabel(ticket.getVehicleType());
            g2d.drawString("Vehicle: " + vehicleType, leftMargin, y);
            y += lineHeight + 5;
            
            // Separator line
            g2d.drawLine(leftMargin, y, leftMargin + availableWidth, y);
            y += 10;
            
            // QR Code - centered
            try {
                String qrContent = QRCodeGenerator.formatTicketQRContent(
                    ticket.getId(),
                    ticket.getFolio(),
                    ticket.getLicensePlate(),
                    convertLocalDateTimeToEpoch(ticket.getEntryDateTime())
                );
                BufferedImage qrImage = QRCodeGenerator.generateQRCodeImage(qrContent);
                int qrSize = Math.min(100, availableWidth - 10);
                int qrX = leftMargin + (availableWidth - qrSize) / 2;
                g2d.drawImage(qrImage, qrX, y, qrSize, qrSize, null);
                y += qrSize + 8;
            } catch (Exception e) {
                g2d.setFont(normalFont);
                g2d.drawString("QR Code generation failed", leftMargin, y);
                y += lineHeight;
            }
            
            // Footer
            g2d.drawLine(leftMargin, y, leftMargin + availableWidth, y);
            y += 8;
            g2d.setFont(smallFont);
            
            String footer = "Keep this ticket";
            fm = g2d.getFontMetrics();
            int footerX = leftMargin + (availableWidth - fm.stringWidth(footer)) / 2;
            g2d.drawString(footer, footerX, y);
            y += 10;
            
            String thanks = "Thank you!";
            fm = g2d.getFontMetrics();
            int thanksX = leftMargin + (availableWidth - fm.stringWidth(thanks)) / 2;
            g2d.drawString(thanks, thanksX, y);
            
            return PAGE_EXISTS;
        }
        
        private String formatLocalDateTime(LocalDateTime dateTime) {
            if (dateTime == null) return "N/A";
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            return sdf.format(Date.from(dateTime.atZone(ZoneId.systemDefault()).toInstant()));
        }
        
        private long convertLocalDateTimeToEpoch(LocalDateTime dateTime) {
            if (dateTime == null) return 0;
            return dateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        }
        
        private String getVehicleTypeLabel(Integer vehicleType) {
            if (vehicleType == null) return "Unknown";
            return switch (vehicleType) {
                case 0 -> "Car";
                case 1 -> "Motorcycle";
                case 2 -> "Truck";
                default -> "Unknown";
            };
        }
    }
}
