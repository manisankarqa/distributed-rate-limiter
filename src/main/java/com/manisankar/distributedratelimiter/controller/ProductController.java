package com.manisankar.distributedratelimiter.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    @GetMapping("/api/products")
    public List<String> getProducts() {

        return List.of(
                "Laptop",
                "Mobile",
                "Headphones",
                "Keyboard");
    }
}