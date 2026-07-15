package com.shopgenius.ai.consumer;

import com.shopgenius.ai.entity.ReviewSummary;
import com.shopgenius.ai.repository.ReviewSummaryRepository;
import com.shopgenius.ai.service.MockAIService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ReviewConsumer {

    private final ReviewSummaryRepository summaryRepository;
    private final MockAIService mockAIService;

    @RabbitListener(queues = "review.queue")
    public void processReview(String message) {
        log.info("📥 AI Service: New review received from RabbitMQ! Message: {}", message);
        
        try {
            // 1. Mock AI se summary generate karo
            ReviewSummary summary = mockAIService.generateSummary(message);
            
            // 2. Summary ko database mein SAVE karo (Yeh step zaroori hai!)
            ReviewSummary savedSummary = summaryRepository.save(summary);
            
            // 3. Success log print karo
            log.info("✅ Review summary SAVED successfully to database! ID: {}, Product: {}, Sentiment: {}", 
                    savedSummary.getId(), savedSummary.getProductId(), savedSummary.getSentiment());
            
        } catch (Exception e) {
            log.error("❌ Error processing or saving review: {}", e.getMessage(), e);
        }
    }
}