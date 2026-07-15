package com.shopgenius.ai.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "review_summaries")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReviewSummary {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private Long reviewId;          // Original review ka ID
    
    private Long productId;         // Kaunse product ka review hai
    
    private String summary;         // AI-generated summary
    
    private String sentiment;       // POSITIVE, NEGATIVE, NEUTRAL
    
    private LocalDateTime createdAt = LocalDateTime.now();
}