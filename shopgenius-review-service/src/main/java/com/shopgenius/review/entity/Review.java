package com.shopgenius.review.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "reviews")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Review {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private Long productId;   // Kaunse product ka review hai
    
    private Long userId;      // Kaunse user ne review diya
    
    private Integer rating;   // 1 se 5 ke beech
    
    @Column(length = 1000)
    private String comment;   // Review text
    
    private LocalDateTime reviewDate = LocalDateTime.now(); // Kab review diya
}