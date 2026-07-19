package com.bikrantj.ratelimiter.service;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import com.bikrantj.ratelimiter.service.config.RateLimiterConfig;
import com.bikrantj.ratelimiter.service.config.RateLimiterType;
import com.bikrantj.ratelimiter.service.impl.RateLimiter;

public class RateLimitingService<K> {
    private final ConcurrentMap<K, RateLimiter> limiters = new ConcurrentHashMap<>();

    public void register(K limiterKey, RateLimiterType type, RateLimiterConfig config) {

        limiters.computeIfAbsent(limiterKey, k -> RateLimiterFactory.create(type, config));
    }

    public boolean allow(K limiterKey, String requestId) {
        RateLimiter limiter = limiters.get(limiterKey);
        if (limiter == null) {
            throw new IllegalArgumentException("No limiter registered for key: " + limiterKey);
        }
        return limiter.allowRequest(requestId);
    }
}
