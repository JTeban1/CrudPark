package com.java.dao;

import com.java.model.Payment;

/**
 * Data Access Object interface for Payment entity
 */
public interface PaymentDao {
    
    /**
     * Save a new payment to database
     */
    Integer save(Payment payment);
}
