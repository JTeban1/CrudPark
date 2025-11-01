package com.java.service;

import com.java.dao.PaymentDao;
import com.java.dao.impl.PaymentDaoImpl;
import com.java.model.Payment;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Service for payment processing
 */
public class PaymentService {
    
    private final PaymentDao paymentDao;
    
    public PaymentService() {
        this.paymentDao = new PaymentDaoImpl();
    }
    
    /**
     * Process and save payment
     * @param ticketId Ticket ID
     * @param amountCharged Amount to charge
     * @param paymentMethod Payment method (0: cash, 1: card, 2: digital wallet)
     * @param operatorId Operator ID processing the payment
     * @return Payment ID if successful, null otherwise
     */
    public Integer processPayment(Integer ticketId, BigDecimal amountCharged, 
                                 Integer paymentMethod, Integer operatorId) {
        if (ticketId == null || amountCharged == null || paymentMethod == null || operatorId == null) {
            return null;
        }
        
        if (amountCharged.compareTo(BigDecimal.ZERO) < 0) {
            return null;
        }
        
        Payment payment = new Payment(
            ticketId,
            amountCharged,
            paymentMethod,
            LocalDateTime.now(),
            operatorId
        );
        
        return paymentDao.save(payment);
    }
    
    /**
     * Get payment method name
     */
    public String getPaymentMethodName(Integer method) {
        return switch (method) {
            case 0 -> "Cash";
            case 1 -> "Card";
            case 2 -> "Digital Wallet";
            default -> "Unknown";
        };
    }
}
