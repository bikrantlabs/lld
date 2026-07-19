package com.bikrantj.ratelimiter.service.config;

public enum RateLimiterType {
    TOKEN_BUCKET,
    SLIDING_WINDOW,
    LEAKY_BUCKET,
    FIXED_WINDOW
}
