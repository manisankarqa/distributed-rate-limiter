package com.manisankar.distributedratelimiter.entity;
import jakarta.persistence.Column;
import jakarta.persistence.*;

@Entity
@Table(name = "rate_limit_config")
public class RateLimitConfig {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String endpoint;

    private Integer requestLimit;

    private Integer timeWindowSeconds;

    private Integer premiumUserLimit;

    private Boolean active;

    public RateLimitConfig() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public void setEndpoint(String endpoint) {
        this.endpoint = endpoint;
    }

    public Integer getRequestLimit() {
        return requestLimit;
    }

    public void setRequestLimit(Integer requestLimit) {
        this.requestLimit = requestLimit;
    }

    public Integer getTimeWindowSeconds() {
        return timeWindowSeconds;
    }

    public void setTimeWindowSeconds(Integer timeWindowSeconds) {
        this.timeWindowSeconds = timeWindowSeconds;
    }

    public Integer getPremiumUserLimit() {
        return premiumUserLimit;
    }

    public void setPremiumUserLimit(Integer premiumUserLimit) {
        this.premiumUserLimit = premiumUserLimit;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }
}