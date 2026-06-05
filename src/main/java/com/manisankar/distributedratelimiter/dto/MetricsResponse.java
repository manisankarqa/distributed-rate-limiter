package com.manisankar.distributedratelimiter.dto;

public class MetricsResponse {

    private String applicationStatus;
    private String redisStatus;
    private long activeConfigurations;

    public MetricsResponse(
            String applicationStatus,
            String redisStatus,
            long activeConfigurations) {

        this.applicationStatus = applicationStatus;
        this.redisStatus = redisStatus;
        this.activeConfigurations = activeConfigurations;
    }

    public String getApplicationStatus() {
        return applicationStatus;
    }

    public String getRedisStatus() {
        return redisStatus;
    }

    public long getActiveConfigurations() {
        return activeConfigurations;
    }
}