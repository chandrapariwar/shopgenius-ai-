package com.shopgenius.order.producer;

import com.shopgenius.order.config.RabbitMQConfig;
import com.shopgenius.order.entity.Order;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j // Logging enable karne ke liye
public class OrderProducer {

    private final RabbitTemplate rabbitTemplate;

    /**
     * Naya order create hone par is method ko call karenge.
     * Yeh order object ko RabbitMQ queue mein bhej dega.
     */
    public void sendOrderEvent(Order order) {
        log.info("📤 Sending order event to RabbitMQ: Order ID = {}", order.getId());
        
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.ORDER_EXCHANGE,
                RabbitMQConfig.ROUTING_KEY,
                order
        );
        
        log.info("✅ Order event sent successfully to queue: {}", RabbitMQConfig.ORDER_QUEUE);
    }
}