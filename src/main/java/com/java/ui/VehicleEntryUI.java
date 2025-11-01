package com.java.ui;

import java.awt.GridLayout;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * Vehicle Entry UI using JOptionPane
 */
public class VehicleEntryUI {
    
    private static final String[] VEHICLE_TYPES = {
        "1 - Bicycle",
        "2 - Motorcycle",
        "3 - Car",
        "4 - Truck"
    };
    
    /**
     * Show vehicle entry dialog
     * @return String array [licensePlate, vehicleType] or null if cancelled
     */
    public String[] showEntryDialog() {
        JPanel panel = new JPanel(new GridLayout(2, 2, 5, 5));
        
        JLabel plateLabel = new JLabel("License Plate:");
        JTextField plateField = new JTextField(15);
        
        JLabel typeLabel = new JLabel("Vehicle Type:");
        JComboBox<String> typeCombo = new JComboBox<>(VEHICLE_TYPES);
        typeCombo.setSelectedIndex(0);
        
        panel.add(plateLabel);
        panel.add(plateField);
        panel.add(typeLabel);
        panel.add(typeCombo);
        
        int result = JOptionPane.showConfirmDialog(null, panel, "Vehicle Entry",
                                                    JOptionPane.OK_CANCEL_OPTION);
        
        if (result == JOptionPane.OK_OPTION) {
            String licensePlate = plateField.getText().trim();
            if (!licensePlate.isEmpty()) {
                String vehicleTypeStr = (String) typeCombo.getSelectedItem();
                String vehicleType = vehicleTypeStr.substring(0, 1);
                return new String[]{licensePlate, vehicleType};
            } else {
                MessageDialog.showWarning("Please enter a license plate.");
                return showEntryDialog(); // Retry
            }
        }
        
        return null;
    }
    
    /**
     * Show successful entry message
     */
    public void showEntrySuccess(String licensePlate, String entryType, String folio, String qrCode) {
        String message = "=== VEHICLE ENTRY REGISTERED ===\n\n" +
                        "License Plate: " + licensePlate + "\n" +
                        "Entry Type: " + entryType + "\n" +
                        "Folio: " + folio + "\n" +
                        "QR Code: " + qrCode;
        MessageDialog.showSuccess(message);
    }
    
    /**
     * Show operation cancelled message
     */
    public void showOperationCancelled() {
        MessageDialog.showInfo("Operation cancelled.");
    }
    
    /**
     * Show error message
     */
    public void showError(String errorMessage) {
        MessageDialog.showError("Error: " + errorMessage);
    }
}
