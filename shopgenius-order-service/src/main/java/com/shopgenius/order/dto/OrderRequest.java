package com.shopgenius.order.dto;

import com.shopgenius.order.entity.ShippingAddress;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderRequest {
    private Long userId;
    private List<OrderItemRequest> items;
    private Double totalAmount;
    private ShippingAddress shippingAddress;
    private String paymentMethod;
}