package com.manisankar.distributedratelimiter.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.manisankar.distributedratelimiter.entity.RateLimitConfig;

@Repository
public interface RateLimitConfigRepository
        extends JpaRepository<RateLimitConfig, Long> {

    Optional<RateLimitConfig> findByEndpoint(String endpoint);
}