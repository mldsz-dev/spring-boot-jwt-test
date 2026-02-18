package com.mldsz.jwt_test.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.mldsz.jwt_test.dto.LoginResponse;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final JwtService jwtService;

    public ResponseEntity<LoginResponse> login(String username, String password) {
        try {
            if (authenticate(username, password)) {
                String token = jwtService.generateToken(username);
                LoginResponse response = new LoginResponse(token, "Login successful");
                return ResponseEntity.ok(response);
            } else {
                LoginResponse response = new LoginResponse(null, "Invalid credentials");
                return ResponseEntity.status(401).body(response);
            }
        } catch (Exception e) {
            LoginResponse response = new LoginResponse(null, "Login failed: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    private boolean authenticate(String username, String password) {
        return username.equals("user") && password.equals("pass");
    }
}
