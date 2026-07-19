package com.bikrantj.ratelimiter.service;

import com.bikrantj.ratelimiter.service.config.RateLimiterConfig;
import com.bikrantj.ratelimiter.service.config.RateLimiterType;
import com.bikrantj.ratelimiter.service.impl.FixedWindowLimiter;
import com.bikrantj.ratelimiter.service.impl.InMemoryTokenBucketStore;
import com.bikrantj.ratelimiter.service.impl.RateLimiter;
import com.bikrantj.ratelimiter.service.impl.TokenBucketLimiter;

public class RateLimiterFactory {
    public static RateLimiter create(RateLimiterType type, RateLimiterConfig config) {
        switch (type) {
            case TOKEN_BUCKET:
                return new TokenBucketLimiter(config, new InMemoryTokenBucketStore());
            case FIXED_WINDOW:
                return new FixedWindowLimiter(config);
            // case SLIDING_WINDOW: return new SlidingWindowRateLimiter(config);
            // case LEAKY_BUCKET: return new LeakyBucketRateLimiter(config);
            default:
                throw new IllegalArgumentException("Not implemented: " + type);
        }
    }
}