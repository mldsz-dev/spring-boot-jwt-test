package com.mldsz.jwt_test.service;

import org.springframework.stereotype.Service;

import com.mldsz.jwt_test.util.JwtUtil;

@Service
public class JwtService {

    public String generateToken(String username) {
        return JwtUtil.generateToken(username);
    }

    public String validateToken(String token) throws Exception {
        return JwtUtil.validateToken(token);
    }
}