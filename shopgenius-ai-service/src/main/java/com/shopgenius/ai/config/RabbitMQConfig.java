package com.shopgenius.ai.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.listener.SimpleMessageListenerContainer;
import org.springframework.amqp.rabbit.listener.adapter.MessageListenerAdapter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
    
    // Queue names (Review aur Order services se)
    public static final String REVIEW_QUEUE = "review.queue";
    public static final String ORDER_QUEUE = "order.queue";
    
    // Review Queue ko manually configure karo (taaki AI service usko sun sake)
    @Bean
    public Queue reviewQueue() {
        return new Queue(REVIEW_QUEUE, true);
    }
    
    // Order Queue ko manually configure karo
    @Bean
    public Queue orderQueue() {
        return new Queue(ORDER_QUEUE, true);
    }
}