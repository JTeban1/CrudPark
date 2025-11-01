package com.java.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

import com.java.dao.OperatorDao;
import com.java.model.Operator;
import com.java.service.PasswordHasherService;
import com.java.util.DatabaseConnection;

/**
 * PostgreSQL implementation of OperatorDao
 */
public class OperatorDaoImpl implements OperatorDao {

    @Override
    public Optional<Operator> findByUsername(String username) {
        String sql = "SELECT * FROM \"Operators\" WHERE \"Username\" = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return Optional.of(mapResultSetToOperator(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding operator by username: " + e.getMessage());
        }
        
        return Optional.empty();
    }

    @Override
    public Optional<Operator> findById(Integer id) {
        String sql = "SELECT * FROM \"Operators\" WHERE \"Id\" = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return Optional.of(mapResultSetToOperator(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding operator by ID: " + e.getMessage());
        }
        
        return Optional.empty();
    }

    @Override
    public boolean isActive(Integer operatorId) {
        Optional<Operator> operator = findById(operatorId);
        return operator.map(Operator::getIsActive).orElse(false);
    }

    @Override
    public boolean verifyCredentials(String username, String password) {
        Optional<Operator> operator = findByUsername(username);
        
        if (operator.isEmpty()) {
            return false;
        }
        
        Operator op = operator.get();
        
        // Check if operator is active
        if (!op.getIsActive()) {
            return false;
        }
        
        // Verify password using BCrypt
        return PasswordHasherService.verifyPassword(password, op.getPassword());
    }

    private Operator mapResultSetToOperator(ResultSet rs) throws SQLException {
        Operator operator = new Operator();
        operator.setId(rs.getInt("Id"));
        operator.setFullName(rs.getString("FullName"));
        operator.setEmail(rs.getString("Email"));
        operator.setUsername(rs.getString("Username"));
        operator.setPassword(rs.getString("Password"));
        operator.setIsActive(rs.getBoolean("IsActive"));
        
        java.sql.Timestamp createdAtTs = rs.getTimestamp("CreatedAt");
        if (createdAtTs != null) {
            operator.setCreatedAt(createdAtTs.toInstant().atOffset(java.time.ZoneOffset.UTC));
        }
        
        java.sql.Timestamp updatedAtTs = rs.getTimestamp("UpdatedAt");
        if (updatedAtTs != null) {
            operator.setUpdatedAt(updatedAtTs.toInstant().atOffset(java.time.ZoneOffset.UTC));
        }
        
        return operator;
    }
}
