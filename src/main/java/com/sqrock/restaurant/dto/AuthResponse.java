package com.sqrock.restaurant.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponse {
    private String token;
    private String tokenType;
    private String name;
    private String email;
    private String role;

    public AuthResponse(String token, String name, String email, String role) {
        this.token = token;
        this.tokenType = "Bearer";
        this.name = name;
        this.email = email;
        this.role = role;
    }
}
