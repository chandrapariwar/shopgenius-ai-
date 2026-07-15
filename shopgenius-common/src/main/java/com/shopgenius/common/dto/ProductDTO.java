package com.shopgenius.common.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data // Getter, Setter, toString, hashCode, equals automatically generate karta hai
@NoArgsConstructor // No-argument constructor
@AllArgsConstructor // All-argument constructor
public class ProductDTO {
    
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private String category;
    private Integer stockQuantity;
}