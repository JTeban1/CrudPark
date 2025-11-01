package com.java.ui;

import com.java.model.Ticket;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import java.awt.GridLayout;
import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;

/**
 * Vehicle Exit UI using JOptionPane
 */
public class VehicleExitUI {
    
    private static final String[] PAYMENT_METHODS = {
        "0 - Cash",
        "1 - Card",
        "2 - Digital Wallet"
    };
    
    private static final DateTimeFormatter FORMATTER = 
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    /**
     * Get license plate for vehicle exit
     */
    public String getLicensePlate() {
        return JOptionPane.showInputDialog(null, 
            "Enter License Plate for Vehicle Exit:",
            "Vehicle Exit",
            JOptionPane.QUESTION_MESSAGE);
    }
    
    /**
     * Show exit dialog with payment method selection
     */
    public String[] showExitDialog(Ticket ticket) {
        String entryTime = ticket.getEntryDateTime().format(FORMATTER);
        
        String infoMessage = "=== VEHICLE EXIT ===\n\n" +
                            "License Plate: " + ticket.getLicensePlate() + "\n" +
                            "Entry Time: " + entryTime + "\n" +
                            "Folio: " + ticket.getFolio() + "\n\n" +
                            "Select payment method:";
        
        JPanel panel = new JPanel(new GridLayout(1, 2, 5, 5));
        JLabel methodLabel = new JLabel("Payment Method:");
        JComboBox<String> methodCombo = new JComboBox<>(PAYMENT_METHODS);
        methodCombo.setSelectedIndex(0);
        
        panel.add(methodLabel);
        panel.add(methodCombo);
        
        int result = JOptionPane.showConfirmDialog(null, panel, 
                                                    infoMessage,
                                                    JOptionPane.OK_CANCEL_OPTION);
        
        if (result == JOptionPane.OK_OPTION) {
            String paymentMethodStr = (String) methodCombo.getSelectedItem();
            String paymentMethod = paymentMethodStr.substring(0, 1);
            return new String[]{paymentMethod};
        }
        
        return null;
    }
    
    /**
     * Show no active ticket message
     */
    public void showNoActiveTicket(String licensePlate) {
        MessageDialog.showInfo("No active ticket found for license plate: " + licensePlate);
    }
    
    /**
     * Show successful exit for member
     */
    public void showMemberExit(String licensePlate) {
        MessageDialog.showSuccess("Member vehicle exit registered.\n\n" +
                                 "License Plate: " + licensePlate + "\n" +
                                 "No charge applied.");
    }
    
    /**
     * Show successful exit with payment
     */
    public void showExitSuccess(String licensePlate, Integer minutes, BigDecimal fee, String paymentMethod) {
        String message = "=== VEHICLE EXIT & PAYMENT ===\n\n" +
                        "License Plate: " + licensePlate + "\n" +
                        "Parking Duration: " + minutes + " minutes\n" +
                        "Amount Charged: $" + fee + "\n" +
                        "Payment Method: " + paymentMethod;
        MessageDialog.showSuccess(message);
    }
    
    /**
     * Show free parking message
     */
    public void showFreeParking(String licensePlate, Integer minutes) {
        MessageDialog.showSuccess("FREE PARKING\n\n" +
                                 "License Plate: " + licensePlate + "\n" +
                                 "Duration: " + minutes + " minutes\n" +
                                 "Within grace period (30 minutes)");
    }
    
    /**
     * Show operation cancelled message
     */
    public void showOperationCancelled() {
        MessageDialog.showInfo("Operation cancelled.");
    }
    
    /**
     * Show error message
     */
    public void showError(String errorMessage) {
        MessageDialog.showError("Error: " + errorMessage);
    }
}
