package com.manisankar.distributedratelimiter.controller;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.manisankar.distributedratelimiter.dto.MetricsResponse;
import com.manisankar.distributedratelimiter.repository.RateLimitConfigRepository;

@RestController
public class MetricsController {

    private final StringRedisTemplate redisTemplate;
    private final RateLimitConfigRepository repository;

    public MetricsController(
            StringRedisTemplate redisTemplate,
            RateLimitConfigRepository repository) {

        this.redisTemplate = redisTemplate;
        this.repository = repository;
    }

    @GetMapping("/metrics")
    public MetricsResponse getMetrics() {

        String redisStatus;

        try {

            redisTemplate.getConnectionFactory()
                    .getConnection()
                    .ping();

            redisStatus = "UP";

        } catch (Exception ex) {

            redisStatus = "DOWN";
        }

        long activeConfigs =
                repository.count();

        return new MetricsResponse(
                "RUNNING",
                redisStatus,
                activeConfigs);
    }
}