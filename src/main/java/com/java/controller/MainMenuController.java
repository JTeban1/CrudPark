package com.java.controller;

import java.util.Optional;

import com.java.model.Membership;
import com.java.model.Operator;
import com.java.model.Ticket;
import com.java.service.TicketPrintingService;
import com.java.service.VehicleService;
import com.java.ui.MainMenuUI;
import com.java.ui.VehicleEntryUI;
import com.java.ui.VehicleExitUI;

/**
 * Controller for main menu and vehicle operations
 */
public class MainMenuController {
    
    private final VehicleService vehicleService;
    private final MainMenuUI mainMenuUI;
    private final VehicleEntryUI entryUI;
    private final VehicleExitUI exitUI;
    private Operator currentOperator;
    
    public MainMenuController(Operator operator) {
        this.currentOperator = operator;
        this.vehicleService = new VehicleService();
        this.mainMenuUI = new MainMenuUI();
        this.entryUI = new VehicleEntryUI();
        this.exitUI = new VehicleExitUI();
    }
    
    /**
     * Show main menu and handle user selection
     * @return false if user wants to exit, true otherwise
     */
    public boolean showMainMenu() {
        int option = mainMenuUI.showMenu(currentOperator);
        
        switch (option) {
            case 1:
                handleVehicleEntry();
                break;
            case 2:
                handleVehicleExit();
                break;
            case 3:
                return false; // Logout
            case 4:
                return false; // Exit system
            default:
                mainMenuUI.showInvalidOption();
        }
        
        return true;
    }
    
    /**
     * Handle vehicle entry process
     */
    private void handleVehicleEntry() {
        String[] entryData = entryUI.showEntryDialog();
        
        if (entryData == null) {
            entryUI.showOperationCancelled();
            return;
        }
        
        String licensePlate = entryData[0];
        Integer vehicleType = Integer.parseInt(entryData[1]);
        
        try {
            Integer ticketId = vehicleService.registerEntry(
                licensePlate,
                vehicleType,
                currentOperator.getId()
            );
            
            if (ticketId != null) {
                Optional<Ticket> ticket = vehicleService.getTicketById(ticketId);
                if (ticket.isPresent()) {
                    Ticket t = ticket.get();
                    String entryType = t.getEntryType() == 0 ? "Member" : "Guest";
                    entryUI.showEntrySuccess(licensePlate, entryType, t.getFolio(), t.getQrCode());
                    
                    // Print the entry ticket
                    TicketPrintingService printingService = new TicketPrintingService();
                    printingService.printEntryTicket(ticketId);
                } else {
                    entryUI.showError("Error retrieving ticket information");
                }
            } else {
                entryUI.showError("Error saving ticket");
            }
        } catch (Exception e) {
            entryUI.showError("Error during vehicle entry: " + e.getMessage());
        }
    }
    
    /**
     * Handle vehicle exit process
     */
    private void handleVehicleExit() {
        String licensePlate = exitUI.getLicensePlate();
        
        if (licensePlate == null || licensePlate.trim().isEmpty()) {
            exitUI.showOperationCancelled();
            return;
        }
        
        // Find active ticket
        Optional<Ticket> activeTicket = vehicleService.findActiveTicket(licensePlate);
        
        if (activeTicket.isEmpty()) {
            exitUI.showNoActiveTicket(licensePlate);
            return;
        }
        
        Ticket ticket = activeTicket.get();
        Optional<Membership> membership = vehicleService.getMembershipInfo(licensePlate);
        
        // Check if it's a member vehicle
        if (membership.isPresent() && membership.get().isValid()) {
            // Member vehicle - exit without charge
            ticket.setExitDateTime(java.time.LocalDateTime.now());
            ticket.setExitOperatorId(currentOperator.getId());
            ticket.setTotalMinutes(vehicleService.calculateDuration(
                ticket.getEntryDateTime(),
                ticket.getExitDateTime()
            ));
            
            vehicleService.registerExit(ticket);
            exitUI.showMemberExit(licensePlate);
            return;
        }
        
        // Guest vehicle - need to calculate and process payment
        String[] exitData = exitUI.showExitDialog(ticket);
        
        if (exitData == null) {
            exitUI.showOperationCancelled();
            return;
        }
        
        Integer paymentMethod = Integer.parseInt(exitData[0]);
        
        try {
            new ExitPaymentController(vehicleService).processExitPayment(
                ticket,
                paymentMethod,
                currentOperator
            );
        } catch (Exception e) {
            exitUI.showError("Error processing exit: " + e.getMessage());
        }
    }
}
