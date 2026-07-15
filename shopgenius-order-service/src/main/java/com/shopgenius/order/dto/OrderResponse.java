package com.shopgenius.order.dto;

import com.shopgenius.order.entity.OrderItem;
import com.shopgenius.order.entity.ShippingAddress;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponse {
    private Long id;
    private Long userId;
    private Double totalAmount;
    private String status;
    private String paymentMethod;
    private String paymentStatus;
    private ShippingAddress shippingAddress;
    private List<OrderItem> items;
    private LocalDateTime orderDate;
}