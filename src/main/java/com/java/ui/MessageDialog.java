package com.java.ui;

import javax.swing.JOptionPane;

/**
 * Utility class for displaying messages using JOptionPane
 * Provides methods for showing various types of dialogs
 */
public class MessageDialog {

    /**
     * Show an information message
     */
    public static void showInfo(String message) {
        JOptionPane.showMessageDialog(null, message, "Information", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Show a success message
     */
    public static void showSuccess(String message) {
        JOptionPane.showMessageDialog(null, message, "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Show an error message
     */
    public static void showError(String message) {
        JOptionPane.showMessageDialog(null, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    /**
     * Show a warning message
     */
    public static void showWarning(String message) {
        JOptionPane.showMessageDialog(null, message, "Warning", JOptionPane.WARNING_MESSAGE);
    }

    /**
     * Show a confirmation dialog
     * @return true if user clicked Yes, false otherwise
     */
    public static boolean showConfirmation(String message) {
        int result = JOptionPane.showConfirmDialog(null, message, "Confirm", 
                                                   JOptionPane.YES_NO_OPTION, 
                                                   JOptionPane.QUESTION_MESSAGE);
        return result == JOptionPane.YES_OPTION;
    }

    /**
     * Show an input dialog
     * @return user input or null if cancelled
     */
    public static String showInput(String message) {
        return JOptionPane.showInputDialog(null, message, "Input", JOptionPane.QUESTION_MESSAGE);
    }

    /**
     * Show an input dialog with default value
     * @return user input or null if cancelled
     */
    public static String showInput(String message, String defaultValue) {
        return (String) JOptionPane.showInputDialog(null, message, "Input", 
                                                     JOptionPane.QUESTION_MESSAGE, 
                                                     null, null, defaultValue);
    }
}
