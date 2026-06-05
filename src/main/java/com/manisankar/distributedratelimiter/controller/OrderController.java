package com.manisankar.distributedratelimiter.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    @PostMapping("/api/orders")
    public Map<String, String> createOrder() {
        return Map.of(
                "message",
                "Order created successfully");
    }
}