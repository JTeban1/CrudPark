package com.java.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Represents a parking payment
 */
public class Payment {
    private Integer id;
    private Integer ticketId;
    private BigDecimal amountCharged;
    private Integer paymentMethod; // 0: cash, 1: card, 2: digital wallet
    private LocalDateTime paymentDateTime;
    private Integer operatorId;

    // Constructors
    public Payment() {
    }

    public Payment(Integer ticketId, BigDecimal amountCharged, Integer paymentMethod,
                  LocalDateTime paymentDateTime, Integer operatorId) {
        this.ticketId = ticketId;
        this.amountCharged = amountCharged;
        this.paymentMethod = paymentMethod;
        this.paymentDateTime = paymentDateTime;
        this.operatorId = operatorId;
    }

    // Getters and Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getTicketId() {
        return ticketId;
    }

    public void setTicketId(Integer ticketId) {
        this.ticketId = ticketId;
    }

    public BigDecimal getAmountCharged() {
        return amountCharged;
    }

    public void setAmountCharged(BigDecimal amountCharged) {
        this.amountCharged = amountCharged;
    }

    public Integer getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(Integer paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public LocalDateTime getPaymentDateTime() {
        return paymentDateTime;
    }

    public void setPaymentDateTime(LocalDateTime paymentDateTime) {
        this.paymentDateTime = paymentDateTime;
    }

    public Integer getOperatorId() {
        return operatorId;
    }

    public void setOperatorId(Integer operatorId) {
        this.operatorId = operatorId;
    }

    public String getPaymentMethodName() {
        return switch (paymentMethod) {
            case 0 -> "Cash";
            case 1 -> "Card";
            case 2 -> "Digital Wallet";
            default -> "Unknown";
        };
    }

    @Override
    public String toString() {
        return "Payment{" +
                "id=" + id +
                ", ticketId=" + ticketId +
                ", amountCharged=" + amountCharged +
                ", paymentMethod=" + getPaymentMethodName() +
                '}';
    }
}
