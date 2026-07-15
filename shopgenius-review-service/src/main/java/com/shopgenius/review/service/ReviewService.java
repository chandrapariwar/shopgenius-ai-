package com.shopgenius.review.service;

import com.shopgenius.review.entity.Review;
import java.util.List;

public interface ReviewService {
    Review createReview(Review review);
    List<Review> getReviewsByProductId(Long productId);
}