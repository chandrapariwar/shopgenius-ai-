package com.shopgenius.review.producer;

import static java.lang.Math.log;

import com.shopgenius.review.config.RabbitMQConfig;
import com.shopgenius.review.entity.Review;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j // Logging enable karne ke liye
public class ReviewProducer {

    private final RabbitTemplate rabbitTemplate;

    /**
     * Naya review submit hone par is method ko call karenge.
     * Yeh review object ko RabbitMQ queue mein bhej dega.
     */
    public void sendReviewEvent(Review review) {
        log.info("📤 Sending review event to RabbitMQ: Review ID = {}", review.getId());
        
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.REVIEW_EXCHANGE,
                RabbitMQConfig.REVIEW_ROUTING_KEY,
                review
        );
        
        log.info("✅ Review event sent successfully to queue: {}", RabbitMQConfig.REVIEW_QUEUE);
    }
}