package com.subrat.transactionmanager.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.subrat.transactionmanager.dto.LoginRequest;
import com.subrat.transactionmanager.dto.RegisterRequest;
import com.subrat.transactionmanager.service.AuthService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(
            @Validated @RequestBody RegisterRequest request) {

        authService.register(request);
        return ResponseEntity.status(201).body("User registered successfully");
    }

    // ✅ LOGIN ENDPOINT (THIS WAS MISSING)
    @PostMapping("/login")
    public ResponseEntity<?> login(
            @Validated @RequestBody LoginRequest request) {

        String token = authService.login(request);
        return ResponseEntity.ok(token);
    }
}
