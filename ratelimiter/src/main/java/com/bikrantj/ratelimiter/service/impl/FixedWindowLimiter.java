package com.bikrantj.ratelimiter.service.impl;

import com.bikrantj.ratelimiter.service.config.RateLimiterConfig;
import com.bikrantj.ratelimiter.service.config.RateLimiterType;

public class FixedWindowLimiter extends RateLimiter {

    public FixedWindowLimiter(RateLimiterConfig config) {
        super(config, RateLimiterType.FIXED_WINDOW);
    }

    @Override
    public boolean doAllowRequest(String id) {

        return true;
    }

}
