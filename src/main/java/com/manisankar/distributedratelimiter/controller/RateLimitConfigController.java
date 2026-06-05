package com.manisankar.distributedratelimiter.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.manisankar.distributedratelimiter.entity.RateLimitConfig;
import com.manisankar.distributedratelimiter.service.RateLimitConfigService;

@RestController
@RequestMapping("/rate-limit/config")
public class RateLimitConfigController {

    private final RateLimitConfigService service;

    public RateLimitConfigController(RateLimitConfigService service) {
        this.service = service;
    }

    @GetMapping
    public List<RateLimitConfig> getAllConfigs() {
        return service.getAllConfigs();
    }

    @PostMapping
    public RateLimitConfig createConfig(@RequestBody RateLimitConfig config) {
        return service.createConfig(config);
    }

    @PutMapping("/{id}")
    public RateLimitConfig updateConfig(
            @PathVariable Long id,
            @RequestBody RateLimitConfig config) {

        return service.updateConfig(id, config);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteConfig(@PathVariable Long id) {

        service.deleteConfig(id);

        return ResponseEntity.ok("Configuration deleted successfully");
    }
}