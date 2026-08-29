package com.sqrock.restaurant.service;

import com.sqrock.restaurant.dto.OrderItemRequest;
import com.sqrock.restaurant.dto.OrderItemResponse;
import com.sqrock.restaurant.dto.OrderResponse;
import com.sqrock.restaurant.dto.PlaceOrderRequest;
import com.sqrock.restaurant.entity.MenuItem;
import com.sqrock.restaurant.entity.Order;
import com.sqrock.restaurant.entity.OrderItem;
import com.sqrock.restaurant.entity.User;
import com.sqrock.restaurant.exception.BadRequestException;
import com.sqrock.restaurant.exception.ResourceNotFoundException;
import com.sqrock.restaurant.repository.MenuItemRepository;
import com.sqrock.restaurant.repository.OrderRepository;
import com.sqrock.restaurant.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final MenuItemRepository menuItemRepository;
    private final UserRepository userRepository;

    @Transactional
    public OrderResponse placeOrder(String email, PlaceOrderRequest request) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Order order = new Order();
        order.setUser(user);

        BigDecimal totalPrice = BigDecimal.ZERO;
        List<OrderItem> orderItems = new ArrayList<>();

        for (OrderItemRequest itemRequest : request.getItems()) {
            MenuItem menuItem = menuItemRepository.findById(itemRequest.getFoodId())
                    .orElseThrow(() -> new ResourceNotFoundException("Menu item not found with id: " + itemRequest.getFoodId()));

            if (!menuItem.isAvailable()) {
                throw new BadRequestException("Menu item is currently unavailable: " + menuItem.getName());
            }

            BigDecimal itemTotal = menuItem.getPrice().multiply(BigDecimal.valueOf(itemRequest.getQuantity()));
            totalPrice = totalPrice.add(itemTotal);

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setMenuItem(menuItem);
            orderItem.setQuantity(itemRequest.getQuantity());
            
            orderItems.add(orderItem);
        }

        order.setOrderItems(orderItems);
        order.setTotalPrice(totalPrice);

        Order savedOrder = orderRepository.save(order);

        return mapToResponse(savedOrder);
    }

    public List<OrderResponse> getMyOrders(String email) {
        List<Order> orders = orderRepository.findByUserEmailOrderByCreatedAtDesc(email);
        return orders.stream().map(this::mapToResponse).toList();
    }

    private OrderResponse mapToResponse(Order order) {
        List<OrderItemResponse> itemResponses = order.getOrderItems().stream()
                .map(item -> OrderItemResponse.builder()
                        .foodName(item.getMenuItem().getName())
                        .quantity(item.getQuantity())
                        .price(item.getMenuItem().getPrice())
                        .build())
                .toList();

        return OrderResponse.builder()
                .id(order.getId())
                .totalPrice(order.getTotalPrice())
                .status(order.getStatus())
                .createdAt(order.getCreatedAt())
                .items(itemResponses)
                .build();
    }
}
