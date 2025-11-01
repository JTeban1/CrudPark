package com.java.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

import com.java.dao.RateDao;
import com.java.model.Rate;
import com.java.util.DatabaseConnection;

/**
 * PostgreSQL implementation of RateDao
 */
public class RateDaoImpl implements RateDao {

    @Override
    public Optional<Rate> findByVehicleType(Integer vehicleType) {
        String sql = "SELECT * FROM \"Rates\" WHERE \"VehicleType\" = ? LIMIT 1";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, vehicleType);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return Optional.of(mapResultSetToRate(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding rate by vehicle type: " + e.getMessage());
        }
        
        return Optional.empty();
    }

    @Override
    public Optional<Rate> findById(Integer id) {
        String sql = "SELECT * FROM \"Rates\" WHERE \"Id\" = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return Optional.of(mapResultSetToRate(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding rate by ID: " + e.getMessage());
        }
        
        return Optional.empty();
    }

    @Override
    public Optional<Rate> getActiveRate(Integer vehicleType) {
        String sql = "SELECT * FROM \"Rates\" WHERE \"VehicleType\" = ? AND \"IsActive\" = true LIMIT 1";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, vehicleType);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return Optional.of(mapResultSetToRate(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting active rate: " + e.getMessage());
        }
        
        return Optional.empty();
    }

    private Rate mapResultSetToRate(ResultSet rs) throws SQLException {
        Rate rate = new Rate();
        rate.setId(rs.getInt("Id"));
        rate.setRateName(rs.getString("RateName"));
        rate.setHourlyRate(rs.getBigDecimal("HourlyRate"));
        rate.setFractionRate(rs.getBigDecimal("FractionRate"));
        rate.setDailyCap(rs.getBigDecimal("DailyCap"));
        rate.setGracePeriodMinutes(rs.getInt("GracePeriodMinutes"));
        rate.setIsActive(rs.getBoolean("IsActive"));
        
        java.sql.Timestamp createdAtTs = rs.getTimestamp("CreatedAt");
        if (createdAtTs != null) {
            rate.setCreatedAt(createdAtTs.toInstant().atOffset(java.time.ZoneOffset.UTC));
        }
        
        java.sql.Timestamp updatedAtTs = rs.getTimestamp("UpdatedAt");
        if (updatedAtTs != null) {
            rate.setUpdatedAt(updatedAtTs.toInstant().atOffset(java.time.ZoneOffset.UTC));
        }
        
        rate.setVehicleType(rs.getInt("VehicleType"));
        
        return rate;
    }
}
