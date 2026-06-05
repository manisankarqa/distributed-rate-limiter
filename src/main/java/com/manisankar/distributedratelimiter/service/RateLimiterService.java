package com.manisankar.distributedratelimiter.service;

import java.time.Duration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import com.manisankar.distributedratelimiter.dto.RateLimitResult;

@Service
public class RateLimiterService {

    private final StringRedisTemplate redisTemplate;
    private static final Logger logger =
            LoggerFactory.getLogger(RateLimiterService.class);

    public RateLimiterService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public RateLimitResult checkLimit(
            String key,
            int limit,
            long windowSeconds) {

        try {

            Long currentCount =
                    redisTemplate.opsForValue().increment(key);

            if (currentCount != null && currentCount == 1) {

                redisTemplate.expire(
                        key,
                        Duration.ofSeconds(windowSeconds));
            }

            long remaining =
                    Math.max(0, limit - currentCount);

            boolean allowed =
                    currentCount <= limit;

            return new RateLimitResult(
                    allowed,
                    limit,
                    remaining,
                    windowSeconds);

        } catch (Exception ex) {

            logger.error(
                    "Redis unavailable. Falling back to fail-open mode",
                    ex);

            return new RateLimitResult(
                    true,
                    limit,
                    limit,
                    windowSeconds);
        }
    }
}