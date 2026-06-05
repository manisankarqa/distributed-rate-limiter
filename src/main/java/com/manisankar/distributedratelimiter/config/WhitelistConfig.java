package com.manisankar.distributedratelimiter.config;

import java.util.Set;

import org.springframework.stereotype.Component;

@Component
public class WhitelistConfig {

    private final Set<String> whitelistedKeys =
            Set.of(
                    "internal-service",
                    "admin-service"
            );

    public boolean isWhitelisted(String apiKey) {

        if (apiKey == null) {
            return false;
        }

        return whitelistedKeys.contains(apiKey);
    }
}