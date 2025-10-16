package com.example.excel_mongodb_project.auth;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.stereotype.Service;

import com.example.excel_mongodb_project.model.LoginRequest;

@Service
public class AuthService {

    private final JwtUtil jwtUtil;
    
    // Hardcoded credentials for this task [cite: 9]
    private static final String HARDCODED_USERNAME = "admin"; 
    private static final String HARDCODED_PASSWORD = "password";

    public AuthService(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    public String login(LoginRequest request) {
        // Hardcoded credential check [cite: 9]
        if (HARDCODED_USERNAME.equals(request.getUsername()) && HARDCODED_PASSWORD.equals(request.getPassword())) {
            // Successful login, generate token [cite: 8]
            return jwtUtil.generateToken(request.getUsername());
        } else {
            throw new BadCredentialsException("Invalid username or password");
        }
    }
}