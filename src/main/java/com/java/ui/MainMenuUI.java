package com.java.ui;

import com.java.model.Operator;
import javax.swing.JOptionPane;

/**
 * Main menu UI using JOptionPane
 */
public class MainMenuUI {
    
    /**
     * Show main menu and return selected option
     * @return Selected menu option (1-3) or 0 for invalid
     */
    public int showMenu(Operator operator) {
        String menu = "=== PARKING MANAGEMENT SYSTEM ===\n" +
                      "Welcome, " + operator.getFullName() + "\n\n" +
                      "Select an operation:\n" +
                      "1. Vehicle Entry\n" +
                      "2. Vehicle Exit\n" +
                      "3. Logout\n" +
                      "4. Exit System";
        
        String input = JOptionPane.showInputDialog(null, menu, "Main Menu", 
                                                    JOptionPane.QUESTION_MESSAGE);
        
        if (input == null) {
            return 3; // Logout on cancel
        }
        
        try {
            int option = Integer.parseInt(input.trim());
            if (option >= 1 && option <= 4) {
                return option;
            }
        } catch (NumberFormatException e) {
            // Invalid input
        }
        
        return 0; // Invalid option
    }
    
    /**
     * Show invalid option message
     */
    public void showInvalidOption() {
        MessageDialog.showWarning("Invalid option. Please select 1, 2, 3, or 4.");
    }
}
