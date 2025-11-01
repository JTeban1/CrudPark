package com.java;

import com.java.controller.LoginController;
import com.java.controller.MainMenuController;
import com.java.model.Operator;
import com.java.ui.MessageDialog;
import com.java.util.DatabaseConnection;
import javax.swing.JOptionPane;

/**
 * Main application entry point for the Parking Management System
 * Implements MVC pattern with JOptionPane UI
 */
public class App {
    
    public static void main(String[] args) throws Exception {
        
        // Test database connection
        if (!DatabaseConnection.testConnection()) {
            MessageDialog.showError(
                "Database Connection Failed!\n\n" +
                "Please verify your database configuration:\n" +
                "- Check database.properties file\n" +
                "- Verify PostgreSQL server is running\n" +
                "- Ensure the parking database exists\n" +
                "- Check connection credentials"
            );
            System.exit(1);
        }
        
        // Show welcome message
        MessageDialog.showInfo("Welcome to Parking Management System\n\n" +
                              "Please login with your operator credentials");
        
        // Main application loop
        boolean running = true;
        while (running) {
            // Show login screen
            LoginController loginController = new LoginController();
            Operator operator = loginController.showLoginDialog();
            
            if (operator == null) {
                // User cancelled login
                int result = JOptionPane.showConfirmDialog(null,
                    "Do you want to exit the system?",
                    "Confirm Exit",
                    JOptionPane.YES_NO_OPTION);
                
                if (result == JOptionPane.YES_OPTION) {
                    running = false;
                }
                continue;
            }
            
            // Show main menu
            MainMenuController menuController = new MainMenuController(operator);
            boolean sessionActive = true;
            
            while (sessionActive) {
                sessionActive = menuController.showMainMenu();
            }
            
            // Session ended - loop back to login
        }
        
        MessageDialog.showInfo("Thank you for using Parking Management System!\n\n" +
                              "System shutting down...");
        System.exit(0);
    }
}

