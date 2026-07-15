package com.shopgenius.ai.service;

import com.shopgenius.ai.entity.ReviewSummary;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
@Slf4j
public class MockAIService {

    private final Random random = new Random();

    public ReviewSummary generateSummary(String reviewMessage) {
        log.info("🤖 Generating mock AI summary for review...");
        
        String[] mockSummaries = {
            "Customer highly satisfied with the product. Excellent quality and fast delivery.",
            "Positive feedback received. Product met customer expectations.",
            "Great experience shared by customer. Would recommend to others.",
            "Customer appreciates the product features and value for money.",
            "Satisfactory purchase experience with good product quality."
        };
        
        String[] sentiments = {"POSITIVE", "NEUTRAL", "POSITIVE", "POSITIVE", "NEUTRAL"};
        
        int index = random.nextInt(mockSummaries.length);
        
        ReviewSummary summary = new ReviewSummary();
        summary.setReviewId(System.currentTimeMillis()); 
        summary.setProductId(100L + random.nextInt(10)); 
        summary.setSummary(mockSummaries[index]);
        summary.setSentiment(sentiments[index]);
        summary.setCreatedAt(LocalDateTime.now());
        
        log.info("✅ Mock summary generated: {}", summary.getSummary());
        log.info("📊 Sentiment analysis: {}", summary.getSentiment());
        
        return summary;
    }
}