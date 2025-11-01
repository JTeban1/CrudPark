package com.java.service;

import java.util.Optional;

import com.java.dao.OperatorDao;
import com.java.dao.TicketDao;
import com.java.dao.impl.OperatorDaoImpl;
import com.java.dao.impl.TicketDaoImpl;
import com.java.model.Operator;
import com.java.model.Ticket;
import com.java.util.TicketPrinter;

/**
 * Service layer for ticket printing operations.
 * Handles the orchestration of printing tickets with all required information.
 */
public class TicketPrintingService {
    
    private final TicketDao ticketDao;
    private final OperatorDao operatorDao;
    
    public TicketPrintingService() {
        this.ticketDao = new TicketDaoImpl();
        this.operatorDao = new OperatorDaoImpl();
    }
    
    /**
     * Print an entry ticket with all information:
     * - Folio number
     * - License plate
     * - Entry date and time
     * - Operator name
     * - Entry type (Member/Guest)
     * - QR Code
     *
     * @param ticketId The ID of the ticket to print
     * @return true if print dialog was shown and initiated, false otherwise
     */
    public boolean printEntryTicket(Integer ticketId) {
        if (ticketId == null || ticketId <= 0) {
            return false;
        }
        
        // Retrieve ticket information
        Optional<Ticket> ticketOpt = ticketDao.findById(ticketId);
        if (ticketOpt.isEmpty()) {
            return false;
        }
        
        Ticket ticket = ticketOpt.get();
        
        // Retrieve operator information (if entry operator is set)
        Operator operator = null;
        if (ticket.getEntryOperatorId() != null && ticket.getEntryOperatorId() > 0) {
            Optional<Operator> operatorOpt = operatorDao.findById(ticket.getEntryOperatorId());
            if (operatorOpt.isPresent()) {
                operator = operatorOpt.get();
            }
        }
        
        // Send to printer
        TicketPrinter.printEntryTicket(ticket, operator);
        
        return true;
    }
    
    /**
     * Print an entry ticket directly from ticket and operator objects.
     * Useful when you already have the objects loaded.
     *
     * @param ticket The ticket to print
     * @param operator The operator who created the ticket (can be null)
     */
    public void printEntryTicketDirect(Ticket ticket, Operator operator) {
        if (ticket == null) {
            return;
        }
        
        TicketPrinter.printEntryTicket(ticket, operator);
    }
    
    /**
     * Print an entry ticket by folio number
     *
     * @param folio The ticket folio number
     * @return true if print dialog was shown and initiated, false otherwise
     */
    public boolean printEntryTicketByFolio(String folio) {
        if (folio == null || folio.trim().isEmpty()) {
            return false;
        }
        
        // Search for ticket by folio (would need a DAO method for this)
        // For now, this is a placeholder. You may need to add findByFolio to TicketDao
        // Optional<Ticket> ticketOpt = ticketDao.findByFolio(folio);
        
        // TODO: Implement findByFolio in TicketDao if needed
        return false;
    }
}
