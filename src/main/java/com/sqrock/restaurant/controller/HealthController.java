package com.sqrock.restaurant.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;
import java.util.HashMap;

@RestController
public class HealthController {

    @GetMapping("/")
    public Map<String, String> health() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "UP");
        response.put("service", "Restaurant Management API");
        response.put("note", "This is a REST API, not a browsable site. Try GET /plans (SaaS) or GET /menu (Restaurant) for a public example, or see the GitHub repo for the full API reference.");
        response.put("github", "https://github.com/Kevincruz2005/restaurant-management-backend");
        return response;
    }
}
