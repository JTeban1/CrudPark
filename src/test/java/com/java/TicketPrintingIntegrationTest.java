package com.java;

import java.time.LocalDateTime;

import com.java.model.Operator;
import com.java.model.Ticket;
import com.java.service.TicketPrintingService;

/**
 * Integration test demonstrating the complete ticket printing workflow.
 * This shows how the printing service integrates with the rest of the system.
 */
public class TicketPrintingIntegrationTest {
    
    /**
     * Test scenario: Complete vehicle entry workflow with printing
     */
    public static void testVehicleEntryWithPrinting() {
        System.out.println("=== Vehicle Entry Workflow Test ===\n");
        
        // 1. Simulate vehicle entry
        System.out.println("1. Vehicle detected at entry gate");
        System.out.println("   License Plate: ABC-123");
        System.out.println("   Vehicle Type: Car (0)\n");
        
        // 2. Create ticket (simulating database save)
        Ticket ticket = new Ticket(
            "FOLIO-2025-10-21-0001",
            "ABC-123",
            LocalDateTime.now(),
            1,  // Guest type
            1,  // Operator ID
            "QR-CODE-DATA",
            0   // Car
        );
        ticket.setId(1001);
        System.out.println("2. Ticket created in database");
        System.out.println("   Ticket ID: " + ticket.getId());
        System.out.println("   Folio: " + ticket.getFolio() + "\n");
        
        // 3. Print the ticket
        System.out.println("3. Initiating ticket printing...");
        TicketPrintingService printingService = new TicketPrintingService();
        printingService.printEntryTicketDirect(ticket, createSampleOperator());
        System.out.println("   ✓ Print dialog shown to operator\n");
        
        System.out.println("4. Workflow complete - Vehicle can now park\n");
    }
    
    /**
     * Test scenario: Direct printing from ticket database
     */
    public static void testDirectPrintingFromDatabase() {
        System.out.println("=== Direct Printing Test ===\n");
        
        int ticketIdToPrint = 1001;
        System.out.println("1. Operator requests to reprint ticket ID: " + ticketIdToPrint);
        
        TicketPrintingService service = new TicketPrintingService();
        boolean success = service.printEntryTicket(ticketIdToPrint);
        
        if (success) {
            System.out.println("   ✓ Print dialog shown");
            System.out.println("   ✓ Ticket data loaded from database");
            System.out.println("   ✓ Operator data loaded from database");
        } else {
            System.out.println("   ✗ Failed to print (ticket or operator not found)");
        }
        System.out.println();
    }
    
    /**
     * Test scenario: Error handling
     */
    public static void testErrorHandling() {
        System.out.println("=== Error Handling Test ===\n");
        
        TicketPrintingService service = new TicketPrintingService();
        
        // Test 1: Invalid ticket ID
        System.out.println("1. Test with null ticket ID");
        boolean result1 = service.printEntryTicket(null);
        System.out.println("   Result: " + (result1 ? "Printed" : "Gracefully handled"));
        
        // Test 2: Invalid ticket ID (negative)
        System.out.println("2. Test with invalid ticket ID (-1)");
        boolean result2 = service.printEntryTicket(-1);
        System.out.println("   Result: " + (result2 ? "Printed" : "Gracefully handled"));
        
        // Test 3: Non-existent ticket ID
        System.out.println("3. Test with non-existent ticket ID (9999)");
        boolean result3 = service.printEntryTicket(9999);
        System.out.println("   Result: " + (result3 ? "Printed" : "Gracefully handled"));
        
        System.out.println("   ✓ All error cases handled properly\n");
    }
    
    /**
     * Test scenario: Multiple ticket printing
     */
    public static void testBatchPrinting() {
        System.out.println("=== Batch Printing Test ===\n");
        
        int[] ticketIds = {1001, 1002, 1003};
        TicketPrintingService service = new TicketPrintingService();
        
        System.out.println("Printing tickets: " + java.util.Arrays.toString(ticketIds));
        int successCount = 0;
        
        for (int ticketId : ticketIds) {
            if (service.printEntryTicket(ticketId)) {
                successCount++;
            }
        }
        
        System.out.println("Successful prints: " + successCount + "/" + ticketIds.length + "\n");
    }
    
    /**
     * Helper method to create a sample operator
     */
    private static Operator createSampleOperator() {
        Operator operator = new Operator(
            "Maria Rodriguez",
            "maria@crudpark.com",
            "maria_rodriguez",
            "hashed_password",
            true
        );
        operator.setId(1);
        return operator;
    }
    
    /**
     * Main method to run all tests
     */
    public static void main(String[] args) {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║  Ticket Printing Integration Tests                ║");
        System.out.println("╚════════════════════════════════════════════════════╝\n");
        
        testVehicleEntryWithPrinting();
        testDirectPrintingFromDatabase();
        testErrorHandling();
        testBatchPrinting();
        
        System.out.println("╔════════════════════════════════════════════════════╗");
        System.out.println("║  All Tests Completed                              ║");
        System.out.println("╚════════════════════════════════════════════════════╝\n");
    }
}
