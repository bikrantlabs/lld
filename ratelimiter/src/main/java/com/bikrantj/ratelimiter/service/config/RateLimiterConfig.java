package com.bikrantj.ratelimiter.service.config;

public class RateLimiterConfig {
    private int limit;
    private int windowSizeInSeconds;

    public RateLimiterConfig() {
        this(3, 3600); // Default 3 request/minute for free users
    }

    public RateLimiterConfig(int limit, int windowSizeInSeconds) {
        this.limit = limit;
        this.windowSizeInSeconds = windowSizeInSeconds;
    }

    public int getLimit() {
        return this.limit;
    }

    public int getWindowSizeInSeconds() {
        return this.windowSizeInSeconds;
    }
}
