package com.example.assettracking.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class AuthController {

    @PostMapping("/auth/login")
    public Map<String, String> login(@RequestBody Map<String, String> request) {

        String username = request.get("username");
        String password = request.get("password");

        if ("admin".equals(username) && "admin123".equals(password)) {
            return Map.of("message", "Login successful");
        }

        return Map.of("message", "Invalid credentials");
    }

    @PostMapping("/auth/logout")
    public Map<String, String> logout() {
        return Map.of("message", "Logout successful");
    }
}
