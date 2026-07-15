package com.shopgenius.ai.repository;

import com.shopgenius.ai.entity.ReviewSummary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReviewSummaryRepository extends JpaRepository<ReviewSummary, Long> {
    
    Optional<ReviewSummary> findByReviewId(Long reviewId);
    
    List<ReviewSummary> findByProductId(Long productId);
}