package com.manisankar.distributedratelimiter.service;

import java.util.List;
import com.manisankar.distributedratelimiter.exception.ResourceNotFoundException;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.manisankar.distributedratelimiter.entity.RateLimitConfig;
import com.manisankar.distributedratelimiter.repository.RateLimitConfigRepository;

@Service
public class RateLimitConfigService {

    private final RateLimitConfigRepository repository;

    public RateLimitConfigService(RateLimitConfigRepository repository) {
        this.repository = repository;
    }

    public List<RateLimitConfig> getAllConfigs() {
        return repository.findAll();
    }

    public Optional<RateLimitConfig> getConfigById(Long id) {
        return repository.findById(id);
    }

    public RateLimitConfig createConfig(RateLimitConfig config) {
        return repository.save(config);
    }

    public RateLimitConfig updateConfig(Long id, RateLimitConfig config) {

        RateLimitConfig existing = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Config not found"));

        existing.setEndpoint(config.getEndpoint());
        existing.setRequestLimit(config.getRequestLimit());
        existing.setTimeWindowSeconds(config.getTimeWindowSeconds());
        existing.setPremiumUserLimit(config.getPremiumUserLimit());
        existing.setActive(config.getActive());

        return repository.save(existing);
    }

    public void deleteConfig(Long id) {
        repository.deleteById(id);
    }
    
    public RateLimitConfig getConfigByEndpoint(String endpoint) {

        return repository.findByEndpoint(endpoint)
                .orElse(null);
    }
}