package com.java.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.Optional;

import com.java.dao.MembershipDao;
import com.java.model.Membership;
import com.java.util.DatabaseConnection;

/**
 * PostgreSQL implementation of MembershipDao
 */
public class MembershipDaoImpl implements MembershipDao {

    @Override
    public Optional<Membership> findByLicensePlate(String licensePlate) {
        String sql = "SELECT * FROM \"Memberships\" WHERE \"LicensePlate\" = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, licensePlate);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return Optional.of(mapResultSetToMembership(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding membership by license plate: " + e.getMessage());
        }
        
        return Optional.empty();
    }

    @Override
    public Optional<Membership> findById(Integer id) {
        String sql = "SELECT * FROM \"Memberships\" WHERE \"Id\" = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return Optional.of(mapResultSetToMembership(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding membership by ID: " + e.getMessage());
        }
        
        return Optional.empty();
    }

    @Override
    public boolean isValid(String licensePlate) {
        Optional<Membership> membership = findByLicensePlate(licensePlate);
        return membership.map(Membership::isValid).orElse(false);
    }

    @Override
    public void save(Membership membership) {
        String sql = "INSERT INTO \"Memberships\" (\"ClientName\", \"Email\", \"Phone\", \"LicensePlate\", " +
                     "\"StartDate\", \"EndDate\", \"IsActive\", \"CreatedAt\", \"VehicleType\") " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, membership.getClientName());
            stmt.setString(2, membership.getEmail());
            stmt.setString(3, membership.getPhone());
            stmt.setString(4, membership.getLicensePlate());
            stmt.setObject(5, membership.getStartDate());
            stmt.setObject(6, membership.getEndDate());
            stmt.setBoolean(7, membership.getIsActive());
            stmt.setObject(8, membership.getCreatedAt());
            stmt.setInt(9, membership.getVehicleType());
            
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error saving membership: " + e.getMessage());
        }
    }

    @Override
    public void update(Membership membership) {
        String sql = "UPDATE \"Memberships\" SET \"IsActive\" = ?, \"UpdatedAt\" = ? WHERE \"Id\" = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setBoolean(1, membership.getIsActive());
            stmt.setObject(2, LocalDateTime.now());
            stmt.setInt(3, membership.getId());
            
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error updating membership: " + e.getMessage());
        }
    }

    private Membership mapResultSetToMembership(ResultSet rs) throws SQLException {
        Membership membership = new Membership();
        membership.setId(rs.getInt("Id"));
        membership.setClientName(rs.getString("ClientName"));
        membership.setEmail(rs.getString("Email"));
        membership.setPhone(rs.getString("Phone"));
        membership.setLicensePlate(rs.getString("LicensePlate"));
        
        java.sql.Timestamp startDateTs = rs.getTimestamp("StartDate");
        if (startDateTs != null) {
            membership.setStartDate(startDateTs.toLocalDateTime());
        }
        
        java.sql.Timestamp endDateTs = rs.getTimestamp("EndDate");
        if (endDateTs != null) {
            membership.setEndDate(endDateTs.toLocalDateTime());
        }
        
        membership.setIsActive(rs.getBoolean("IsActive"));
        
        java.sql.Timestamp createdAtTs = rs.getTimestamp("CreatedAt");
        if (createdAtTs != null) {
            membership.setCreatedAt(createdAtTs.toInstant().atOffset(java.time.ZoneOffset.UTC));
        }
        
        java.sql.Timestamp updatedAtTs = rs.getTimestamp("UpdatedAt");
        if (updatedAtTs != null) {
            membership.setUpdatedAt(updatedAtTs.toInstant().atOffset(java.time.ZoneOffset.UTC));
        }
        
        membership.setVehicleType(rs.getInt("VehicleType"));
        
        return membership;
    }
}
