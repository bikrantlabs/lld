package com.bikrantj.ratelimiter.service.impl;

import com.bikrantj.ratelimiter.service.config.RateLimiterConfig;
import com.bikrantj.ratelimiter.service.config.RateLimiterType;

public abstract class RateLimiter {
    protected RateLimiterConfig config;
    protected RateLimiterType type;

    public RateLimiter(RateLimiterConfig config, RateLimiterType type) {
        if (config.getWindowSizeInSeconds() <= 0) {
            throw new IllegalArgumentException("windowSizeInSeconds must be > 0");
        }
        if (config.getLimit() < 0) {
            throw new IllegalArgumentException("limit must be >= 0");
        }
        this.config = config;
        this.type = type;
    }

    public final boolean allowRequest(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("id must not be null or blank");
        }
        return doAllowRequest(id);
    }

    protected abstract boolean doAllowRequest(String id);

}
