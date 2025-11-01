package com.java.service;

import com.java.dao.OperatorDao;
import com.java.dao.impl.OperatorDaoImpl;
import com.java.model.Operator;
import java.util.Optional;

/**
 * Service for operator authentication
 */
public class AuthenticationService {
    
    private final OperatorDao operatorDao;
    
    public AuthenticationService() {
        this.operatorDao = new OperatorDaoImpl();
    }
    
    /**
     * Authenticate operator with username and password
     * @return Operator if authentication successful, empty Optional otherwise
     */
    public Optional<Operator> authenticate(String username, String password) {
        if (username == null || username.trim().isEmpty() || 
            password == null || password.trim().isEmpty()) {
            return Optional.empty();
        }
        
        if (operatorDao.verifyCredentials(username, password)) {
            return operatorDao.findByUsername(username);
        }
        
        return Optional.empty();
    }
    
    /**
     * Check if operator is active
     */
    public boolean isOperatorActive(Integer operatorId) {
        return operatorDao.isActive(operatorId);
    }
}
