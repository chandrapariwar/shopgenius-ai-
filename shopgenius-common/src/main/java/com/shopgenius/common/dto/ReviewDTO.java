package com.shopgenius.common.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReviewDTO {
    
    private Long id;
    private Long productId;
    private Long userId;
    private Integer rating; // 1 se 5 ke beech
    private String comment;
}