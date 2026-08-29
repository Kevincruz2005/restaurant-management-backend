package com.sqrock.restaurant.dto;

import com.sqrock.restaurant.enums.Category;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class MenuItemResponse {
    private Long id;
    private String name;
    private Category category;
    private BigDecimal price;
    private String description;
    private String imageUrl;
    private boolean isAvailable;
}
