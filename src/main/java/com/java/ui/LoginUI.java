package com.java.ui;

import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import java.awt.GridLayout;

/**
 * Login UI using JOptionPane
 */
public class LoginUI {
    
    /**
     * Show login dialog with username and password fields
     * @return String array [username, password] or null if cancelled
     */
    public String[] showLoginDialog() {
        JPanel panel = new JPanel(new GridLayout(2, 2, 5, 5));
        JLabel userLabel = new JLabel("Username:");
        JTextField userField = new JTextField(15);
        JLabel passLabel = new JLabel("Password:");
        JPasswordField passField = new JPasswordField(15);
        
        panel.add(userLabel);
        panel.add(userField);
        panel.add(passLabel);
        panel.add(passField);
        
        int result = JOptionPane.showConfirmDialog(null, panel, "Operator Login",
                                                    JOptionPane.OK_CANCEL_OPTION);
        
        if (result == JOptionPane.OK_OPTION) {
            String username = userField.getText();
            String password = new String(passField.getPassword());
            return new String[]{username, password};
        }
        
        return null;
    }
    
    /**
     * Show authentication error message
     */
    public void showAuthenticationError() {
        MessageDialog.showError("Invalid username or password.\n\nPlease try again.");
    }
}
