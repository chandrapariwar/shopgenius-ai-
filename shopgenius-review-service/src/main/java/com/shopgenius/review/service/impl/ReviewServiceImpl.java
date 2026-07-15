package com.shopgenius.review.service.impl;

import com.shopgenius.review.entity.Review;
import com.shopgenius.review.producer.ReviewProducer;
import com.shopgenius.review.repository.ReviewRepository;
import com.shopgenius.review.service.ReviewService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j // Logging ke liye
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final ReviewProducer reviewProducer;

    @Override
    public Review createReview(Review review) {
        // 1. Review ko database mein save karo
        Review savedReview = reviewRepository.save(review);
        log.info("✅ Review saved to database with ID: {}", savedReview.getId());

        // 2. RabbitMQ mein message bhejo (AI summary ke liye)
        reviewProducer.sendReviewEvent(savedReview);

        return savedReview;
    }

    @Override
    public List<Review> getReviewsByProductId(Long productId) {
        return reviewRepository.findByProductId(productId);
    }
}