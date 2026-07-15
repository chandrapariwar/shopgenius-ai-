package com.shopgenius.review.repository;

import com.shopgenius.review.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    
    // Product ID se saare reviews dhundhne ke liye
    List<Review> findByProductId(Long productId);
    
    // User ID se saare reviews dhundhne ke liye
    List<Review> findByUserId(Long userId);
    
    // Product aur User ke combination se reviews dhundhne ke liye
    List<Review> findByProductIdAndUserId(Long productId, Long userId);
}