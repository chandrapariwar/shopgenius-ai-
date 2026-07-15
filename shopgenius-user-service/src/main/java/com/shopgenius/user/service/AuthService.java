package com.shopgenius.user.service;

import com.shopgenius.user.entity.User;
import com.shopgenius.user.repository.UserRepository;
import com.shopgenius.user.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    // 1. Register Logic
    public User register(User user) {
        // Check karo ki username ya email pehle se toh nahi hai
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new RuntimeException("Username already exists!");
        }
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already registered!");
        }

        // Password ko plain text se encrypted (BCrypt) mein badlo
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        
        // User ko database mein save karo
        return userRepository.save(user);
    }

    // 2. Login Logic
    public String login(String username, String password) {
        // Database se user dhundho
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        // Password match karo (Plain text vs Encrypted hash)
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }
        
        // Agar sab sahi hai, toh JWT Token generate karo
        return jwtUtil.generateToken(username);
    }
}