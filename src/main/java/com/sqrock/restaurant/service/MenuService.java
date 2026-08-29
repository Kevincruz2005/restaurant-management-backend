package com.sqrock.restaurant.service;

import com.sqrock.restaurant.dto.MenuItemRequest;
import com.sqrock.restaurant.dto.MenuItemResponse;
import com.sqrock.restaurant.entity.MenuItem;
import com.sqrock.restaurant.enums.Category;
import com.sqrock.restaurant.exception.BadRequestException;
import com.sqrock.restaurant.exception.ResourceNotFoundException;
import com.sqrock.restaurant.repository.MenuItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MenuService {

    private final MenuItemRepository menuItemRepository;

    public MenuItemResponse addItem(MenuItemRequest request) {
        Category category;
        try {
            category = Category.valueOf(request.getCategory().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new BadRequestException("Invalid category. Must be STARTER, MAIN_COURSE, DESSERT, or DRINKS");
        }

        MenuItem menuItem = MenuItem.builder()
                .name(request.getName())
                .category(category)
                .price(request.getPrice())
                .description(request.getDescription())
                .imageUrl(request.getImageUrl())
                .isAvailable(request.getIsAvailable() != null ? request.getIsAvailable() : true)
                .build();

        menuItemRepository.save(menuItem);

        return mapToResponse(menuItem);
    }

    public MenuItemResponse updateItem(Long id, MenuItemRequest request) {
        MenuItem menuItem = menuItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Menu item not found with id: " + id));

        Category category;
        try {
            category = Category.valueOf(request.getCategory().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new BadRequestException("Invalid category. Must be STARTER, MAIN_COURSE, DESSERT, or DRINKS");
        }

        menuItem.setName(request.getName());
        menuItem.setCategory(category);
        menuItem.setPrice(request.getPrice());
        menuItem.setDescription(request.getDescription());
        menuItem.setImageUrl(request.getImageUrl());
        if (request.getIsAvailable() != null) {
            menuItem.setAvailable(request.getIsAvailable());
        }

        menuItemRepository.save(menuItem);

        return mapToResponse(menuItem);
    }

    public void deleteItem(Long id) {
        if (!menuItemRepository.existsById(id)) {
            throw new ResourceNotFoundException("Menu item not found with id: " + id);
        }
        menuItemRepository.deleteById(id);
    }

    private MenuItemResponse mapToResponse(MenuItem item) {
        return MenuItemResponse.builder()
                .id(item.getId())
                .name(item.getName())
                .category(item.getCategory())
                .price(item.getPrice())
                .description(item.getDescription())
                .imageUrl(item.getImageUrl())
                .isAvailable(item.isAvailable())
                .build();
    }
}
