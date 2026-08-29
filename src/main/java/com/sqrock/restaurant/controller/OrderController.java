package com.sqrock.restaurant.controller;

import com.sqrock.restaurant.dto.OrderResponse;
import com.sqrock.restaurant.dto.PlaceOrderRequest;
import com.sqrock.restaurant.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderResponse> placeOrder(
            Authentication authentication,
            @Valid @RequestBody PlaceOrderRequest request) {
        
        String email = authentication.getName(); // Email is the subject in the JWT token
        return new ResponseEntity<>(orderService.placeOrder(email, request), HttpStatus.CREATED);
    }

    @org.springframework.web.bind.annotation.GetMapping("/my-orders")
    public ResponseEntity<java.util.List<OrderResponse>> getMyOrders(Authentication authentication) {
        String email = authentication.getName();
        return ResponseEntity.ok(orderService.getMyOrders(email));
    }
}
