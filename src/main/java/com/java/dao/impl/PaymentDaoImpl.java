package com.java.dao.impl;

import com.java.dao.PaymentDao;
import com.java.model.Payment;
import com.java.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * PostgreSQL implementation of PaymentDao
 */
public class PaymentDaoImpl implements PaymentDao {

    @Override
    public Integer save(Payment payment) {
        String sql = "INSERT INTO \"Payments\" (\"TicketId\", \"AmountCharged\", \"PaymentMethod\", " +
                     "\"PaymentDateTime\", \"OperatorId\") VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setInt(1, payment.getTicketId());
            stmt.setBigDecimal(2, payment.getAmountCharged());
            stmt.setInt(3, payment.getPaymentMethod());
            stmt.setObject(4, payment.getPaymentDateTime());
            stmt.setInt(5, payment.getOperatorId());
            
            stmt.executeUpdate();
            
            ResultSet generatedKeys = stmt.getGeneratedKeys();
            if (generatedKeys.next()) {
                return generatedKeys.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("Error saving payment: " + e.getMessage());
        }
        
        return null;
    }
}
