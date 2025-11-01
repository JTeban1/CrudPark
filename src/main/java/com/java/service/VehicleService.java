package com.java.service;

import com.java.dao.MembershipDao;
import com.java.dao.TicketDao;
import com.java.dao.impl.MembershipDaoImpl;
import com.java.dao.impl.TicketDaoImpl;
import com.java.model.Membership;
import com.java.model.Ticket;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

/**
 * Service for vehicle entry and exit operations
 */
public class VehicleService {
    
    private final MembershipDao membershipDao;
    private final TicketDao ticketDao;
    
    public VehicleService() {
        this.membershipDao = new MembershipDaoImpl();
        this.ticketDao = new TicketDaoImpl();
    }
    
    /**
     * Register vehicle entry
     * Checks if membership is valid
     * @return Ticket ID if successful
     */
    public Integer registerEntry(String licensePlate, Integer vehicleType, Integer operatorId) {
        if (licensePlate == null || licensePlate.trim().isEmpty()) {
            return null;
        }
        
        LocalDateTime now = LocalDateTime.now();
        String folio = generateFolio();
        String qrCode = generateQRCode(folio);
        
        // Check if vehicle has valid membership
        Integer entryType = 1; // Default: guest
        Integer membershipId = null;
        
        Optional<Membership> membership = membershipDao.findByLicensePlate(licensePlate);
        if (membership.isPresent() && membership.get().isValid()) {
            entryType = 0; // Member entry
            membershipId = membership.get().getId();
        }
        
        Ticket ticket = new Ticket(
            folio,
            licensePlate.toUpperCase(),
            now,
            entryType,
            operatorId,
            qrCode,
            vehicleType
        );
        
        if (membershipId != null) {
            ticket.setMembershipId(membershipId);
        }
        
        return ticketDao.save(ticket);
    }
    
    /**
     * Find active ticket for license plate
     */
    public Optional<Ticket> findActiveTicket(String licensePlate) {
        return ticketDao.findActiveByLicensePlate(licensePlate);
    }
    
    /**
     * Get membership info by license plate
     */
    public Optional<Membership> getMembershipInfo(String licensePlate) {
        return membershipDao.findByLicensePlate(licensePlate);
    }
    
    /**
     * Get ticket by ID
     */
    public Optional<Ticket> getTicketById(Integer ticketId) {
        return ticketDao.findById(ticketId);
    }
    
    /**
     * Update ticket with exit information
     */
    public void registerExit(Ticket ticket) {
        ticketDao.updateExit(ticket);
    }
    
    /**
     * Calculate parking duration in minutes
     */
    public Integer calculateDuration(LocalDateTime entryTime, LocalDateTime exitTime) {
        if (entryTime == null || exitTime == null || exitTime.isBefore(entryTime)) {
            return 0;
        }
        return (int) java.time.temporal.ChronoUnit.MINUTES.between(entryTime, exitTime);
    }
    
    private String generateFolio() {
        return "FOLIO-" + System.currentTimeMillis();
    }
    
    private String generateQRCode(String folio) {
        return "QR-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
