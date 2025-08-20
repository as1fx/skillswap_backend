package com.nax.skillswap_backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nax.skillswap_backend.dto.JwtResponse;
import com.nax.skillswap_backend.dto.LoginRequest;
import com.nax.skillswap_backend.dto.RegisterRequest;
import com.nax.skillswap_backend.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "${frontend.url}")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody RegisterRequest request) {
        try {
            JwtResponse response = authService.registerUser(request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Registration failed: " + e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> authenticateUser(@Valid @RequestBody LoginRequest request) {
        try {
            System.out.println("Login attempt for: " + request.getUsernameOrEmail());
            JwtResponse response = authService.loginUser(request);
            System.out.println("Login successful for: " + request.getUsernameOrEmail());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            System.err.println("Login failed for " + request.getUsernameOrEmail() + ": " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Login failed: " + e.getMessage());
        }
    }
}
