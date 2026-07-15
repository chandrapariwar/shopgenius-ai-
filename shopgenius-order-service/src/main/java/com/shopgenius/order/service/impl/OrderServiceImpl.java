package com.shopgenius.order.service.impl;

import com.shopgenius.order.entity.Order;
import com.shopgenius.order.repository.OrderRepository;
import com.shopgenius.order.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    @Override
    public Order createOrder(Order order) {
        log.info("Creating new order for userId: {}", order.getUserId());
        return orderRepository.save(order);
    }

    @Override
    public List<Order> getOrdersByUserId(Long userId) {
        log.info("Fetching orders for userId: {}", userId);
        return orderRepository.findByUserId(userId);
    }

    @Override
    public Order getOrderById(Long id) {
        log.info("Fetching order by id: {}", id);
        return orderRepository.findById(id).orElse(null);
    }
}