package com.sqrock.restaurant.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class OrderItemResponse {
    private String foodName;
    private int quantity;
    private BigDecimal price;
}
