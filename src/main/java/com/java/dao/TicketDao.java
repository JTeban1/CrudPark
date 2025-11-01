package com.java.dao;

import com.java.model.Ticket;
import java.util.Optional;

/**
 * Data Access Object interface for Ticket entity
 */
public interface TicketDao {
    
    /**
     * Save a new ticket to database
     */
    Integer save(Ticket ticket);
    
    /**
     * Find ticket by ID
     */
    Optional<Ticket> findById(Integer id);
    
    /**
     * Find active ticket by license plate (no exit date)
     */
    Optional<Ticket> findActiveByLicensePlate(String licensePlate);
    
    /**
     * Update ticket with exit information
     */
    void updateExit(Ticket ticket);
}
