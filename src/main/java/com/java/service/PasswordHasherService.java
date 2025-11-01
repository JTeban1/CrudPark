package com.java.service;

import at.favre.lib.crypto.bcrypt.BCrypt;

/**
 * Service for hashing and verifying passwords using BCrypt.
 * Mirrors the C# BCryptPasswordHasher implementation.
 */
public class PasswordHasherService {
    
    // The difficulty factor (10) is secure for most applications.
    // A higher cost means more security, but more processing time.
    private static final int HASH_WORK_FACTOR = 10;
    
    /**
     * Hashes a password using BCrypt.
     * BCrypt automatically handles the salt (random value) and includes it in the final hash.
     *
     * @param password the plain text password to hash
     * @return the hashed password
     */
    public static String hashPassword(String password) {
        return BCrypt.withDefaults().hashToString(HASH_WORK_FACTOR, password.toCharArray());
    }
    
    /**
     * Verifies a password against a BCrypt hash.
     * BCrypt extracts the salt from the hashedPassword and uses it for verification.
     *
     * @param password the plain text password to verify
     * @param hashedPassword the hashed password from the database
     * @return true if the password matches, false otherwise
     */
    public static boolean verifyPassword(String password, String hashedPassword) {
        try {
            BCrypt.Result result = BCrypt.verifyer().verify(password.toCharArray(), hashedPassword);
            return result.verified;
        } catch (IllegalArgumentException e) {
            // Handle case where the hash doesn't have the expected BCrypt format (e.g., old or invalid hash)
            System.err.println("Invalid BCrypt hash format: " + e.getMessage());
            return false;
        }
    }
}
