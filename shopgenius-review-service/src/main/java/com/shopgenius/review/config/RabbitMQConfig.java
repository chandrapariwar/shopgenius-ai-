package com.shopgenius.review.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
    
    // Queue ka naam (Yahan messages store honge)
    public static final String REVIEW_QUEUE = "review.queue";
    
    // Exchange ka naam (Messages ko route karega)
    public static final String REVIEW_EXCHANGE = "review.exchange";
    
    // Routing Key (Exchange ko batata hai ki message kahan bhejna hai)
    public static final String REVIEW_ROUTING_KEY = "review.routing.key";
    
    // 1. Queue Define Karo
    @Bean
    public Queue reviewQueue() {
        return new Queue(REVIEW_QUEUE, true); // true = durable (RabbitMQ restart hone par bhi queue survive karegi)
    }
    
    // 2. Exchange Define Karo
    @Bean
    public DirectExchange reviewExchange() {
        return new DirectExchange(REVIEW_EXCHANGE);
    }
    
    // 3. Binding (Queue ko Exchange ke sath jodna)
    @Bean
    public Binding binding(Queue reviewQueue, DirectExchange reviewExchange) {
        return BindingBuilder.bind(reviewQueue).to(reviewExchange).with(REVIEW_ROUTING_KEY);
    }
    
    // 4. Message Converter (Java objects ko JSON mein convert karne ke liye)
    @Bean
    public Jackson2JsonMessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter();
    }
    
    // 5. RabbitTemplate (Messages bhejne ke liye)
    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory, Jackson2JsonMessageConverter messageConverter) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(messageConverter);
        return template;
    }
}