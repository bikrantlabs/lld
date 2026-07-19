package com.bikrantj.ratelimiter.service.impl;

import com.bikrantj.ratelimiter.service.config.RateLimiterConfig;
import com.bikrantj.ratelimiter.service.config.RateLimiterType;
import com.bikrantj.ratelimiter.service.storage.TokenBucketStore;

public class TokenBucketLimiter extends RateLimiter {

    private final TokenBucketStore storage;

    public TokenBucketLimiter(RateLimiterConfig config, TokenBucketStore storage) {
        super(config, RateLimiterType.TOKEN_BUCKET);
        this.storage = storage;
    }

    @Override
    public boolean doAllowRequest(String id) {
        int capacity = config.getLimit();
        double refillTokensPerSecond = (double) config.getLimit() / config.getWindowSizeInSeconds();

        return storage.tryConsume(id, capacity, refillTokensPerSecond);
    }

}
