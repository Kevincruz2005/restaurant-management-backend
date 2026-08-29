package com.sqrock.restaurant.repository;

import com.sqrock.restaurant.entity.MenuItem;
import com.sqrock.restaurant.enums.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {
    List<MenuItem> findByCategory(Category category);
    List<MenuItem> findByNameContainingIgnoreCase(String name);
    List<MenuItem> findByCategoryAndNameContainingIgnoreCase(Category category, String name);
}
