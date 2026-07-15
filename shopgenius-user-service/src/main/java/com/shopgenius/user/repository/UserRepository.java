package com.shopgenius.user.repository;

import com.shopgenius.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    // Username se user dhundhne ke liye (Login ke time use hoga)
    Optional<User> findByUsername(String username);
    
    // Email se user dhundhne ke liye (Registration ke time check karne ke liye)
    Optional<User> findByEmail(String email);
    
    // Check karne ke liye ki username already exists hai ya nahi
    Boolean existsByUsername(String username);
    
    // Check karne ke liye ki email already registered hai ya nahi
    Boolean existsByEmail(String email);
}