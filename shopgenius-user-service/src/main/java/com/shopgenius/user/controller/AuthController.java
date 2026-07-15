package com.shopgenius.user.controller;

import com.shopgenius.user.entity.User;
import com.shopgenius.user.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    // 1. Register API
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        try {
            User registeredUser = authService.register(user);
            return ResponseEntity.ok(registeredUser);
        } catch (RuntimeException e) {
            // Agar username/email already exist karta hai
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 2. Login API
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> loginRequest) {
        String username = loginRequest.get("username");
        String password = loginRequest.get("password");

        try {
            String token = authService.login(username, password);
            // Token ko JSON format mein return karo
            return ResponseEntity.ok(Map.of("token", token));
        } catch (RuntimeException e) {
            // Agar user nahi mila ya password galat hai
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}