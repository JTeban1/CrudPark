package com.java.controller;

import com.java.service.AuthenticationService;
import com.java.ui.LoginUI;
import com.java.model.Operator;
import java.util.Optional;

/**
 * Controller for operator login
 */
public class LoginController {
    
    private final AuthenticationService authService;
    private final LoginUI loginUI;
    
    public LoginController() {
        this.authService = new AuthenticationService();
        this.loginUI = new LoginUI();
    }
    
    /**
     * Show login dialog and handle authentication
     * @return Authenticated Operator if successful, null otherwise
     */
    public Operator showLoginDialog() {
        while (true) {
            String[] credentials = loginUI.showLoginDialog();
            
            if (credentials == null) {
                // User cancelled
                return null;
            }
            
            String username = credentials[0];
            String password = credentials[1];
            
            Optional<Operator> operator = authService.authenticate(username, password);
            
            if (operator.isPresent()) {
                return operator.get();
            } else {
                loginUI.showAuthenticationError();
            }
        }
    }
}
