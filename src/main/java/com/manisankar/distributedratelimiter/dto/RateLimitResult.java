package com.manisankar.distributedratelimiter.dto;

public class RateLimitResult {

    private boolean allowed;
    private long limit;
    private long remaining;
    private long reset;

    public RateLimitResult(boolean allowed,
                           long limit,
                           long remaining,
                           long reset) {
        this.allowed = allowed;
        this.limit = limit;
        this.remaining = remaining;
        this.reset = reset;
    }

    public boolean isAllowed() {
        return allowed;
    }

    public long getLimit() {
        return limit;
    }

    public long getRemaining() {
        return remaining;
    }

    public long getReset() {
        return reset;
    }
}