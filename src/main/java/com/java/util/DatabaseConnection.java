package com.java.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Simple database connection manager
 * Handles PostgreSQL connection using JDBC
 */
public class DatabaseConnection {
    
    private static String DB_URL;
    private static String DB_USER;
    private static String DB_PASSWORD;
    
    // Load configuration when class is loaded
    static {
        loadConfiguration();
    }
    
    /**
     * Load database configuration from properties file
     */
    private static void loadConfiguration() {
        // Check if test mode is enabled (for integration tests)
        String testMode = System.getProperty("test.mode");
        if ("true".equals(testMode)) {
            DB_URL = System.getProperty("db.url", "jdbc:postgresql://localhost:5432/crudpark_test");
            DB_USER = System.getProperty("db.username", "postgres");
            DB_PASSWORD = System.getProperty("db.password", "password");
            
            try {
                Class.forName("org.postgresql.Driver");
                System.out.println("✓ Test database configuration loaded");
            } catch (ClassNotFoundException e) {
                System.err.println("⚠ PostgreSQL JDBC Driver not found: " + e.getMessage());
            }
            return;
        }
        
        Properties props = new Properties();
        try {
            // Try to load from classpath
            InputStream input = DatabaseConnection.class.getClassLoader()
                    .getResourceAsStream("config/database.properties");
            
            if (input == null) {
                throw new IOException("Unable to find config/database.properties in classpath");
            }
            
            props.load(input);
            
            DB_URL = props.getProperty("db.url");
            DB_USER = props.getProperty("db.username");
            DB_PASSWORD = props.getProperty("db.password");
            
            // Load PostgreSQL JDBC driver
            Class.forName(props.getProperty("db.driver"));
            
            System.out.println("✓ Database configuration loaded");
            
            input.close();
            
        } catch (IOException e) {
            System.err.println("⚠ Error loading database.properties: " + e.getMessage());
            System.err.println("  Make sure config/database.properties exists in classpath");
        } catch (ClassNotFoundException e) {
            System.err.println("⚠ PostgreSQL JDBC Driver not found: " + e.getMessage());
            System.err.println("  Make sure postgresql jar is in classpath");
        }
    }
    
    /**
     * Get a new database connection
     * 
     * @return Connection object
     * @throws SQLException if connection fails
     */
    public static Connection getConnection() throws SQLException {
        System.out.println("🔌 Connecting to PostgreSQL database: " + DB_URL);
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }
    
    /**
     * Test database connection
     * 
     * @return true if connection is successful
     */
    public static boolean testConnection() {
        try (Connection conn = getConnection()) {
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            System.err.println("⚠ Database connection test failed: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Close a connection safely
     * 
     * @param conn Connection to close
     */
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                System.err.println("⚠ Error closing connection: " + e.getMessage());
            }
        }
    }
}
