package com.java.controller;

import java.math.BigDecimal;

import com.java.model.Operator;
import com.java.model.Ticket;
import com.java.service.PaymentService;
import com.java.service.RateCalculationService;
import com.java.service.VehicleService;
import com.java.ui.VehicleExitUI;

/**
 * Controller for handling vehicle exit and payment processing
 */
public class ExitPaymentController {
    
    private final VehicleService vehicleService;
    private final RateCalculationService rateService;
    private final PaymentService paymentService;
    private final VehicleExitUI exitUI;
    
    public ExitPaymentController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
        this.rateService = new RateCalculationService();
        this.paymentService = new PaymentService();
        this.exitUI = new VehicleExitUI();
    }
    
    /**
     * Process vehicle exit with payment
     * 
     * Future Enhancement: Add exit receipt printing via TicketPrintingService
     * when exit ticket printing is implemented
     */
    public void processExitPayment(Ticket ticket, Integer paymentMethod, Operator operator) {
        // Update exit information
        ticket.setExitDateTime(java.time.LocalDateTime.now());
        ticket.setExitOperatorId(operator.getId());
        
        // Calculate duration
        Integer totalMinutes = vehicleService.calculateDuration(
            ticket.getEntryDateTime(),
            ticket.getExitDateTime()
        );
        ticket.setTotalMinutes(totalMinutes);
        
        // Calculate fee
        BigDecimal fee = rateService.calculateFee(ticket.getVehicleType(), totalMinutes);
        
        // Save ticket with exit information
        vehicleService.registerExit(ticket);
        
        // Process payment if fee > 0
        if (fee != null && fee.compareTo(BigDecimal.ZERO) > 0) {
            Integer paymentId = paymentService.processPayment(
                ticket.getId(),
                fee,
                paymentMethod,
                operator.getId()
            );
            
            if (paymentId != null) {
                exitUI.showExitSuccess(
                    ticket.getLicensePlate(),
                    totalMinutes,
                    fee,
                    paymentService.getPaymentMethodName(paymentMethod)
                );
            } else {
                exitUI.showError("Error processing payment");
            }
        } else if (fee != null) {
            // Free parking (within grace period)
            exitUI.showFreeParking(ticket.getLicensePlate(), totalMinutes);
        } else {
            exitUI.showError("Error calculating parking fee");
        }
    }
    
}
