package com.bikrantj.ratelimiter.service.storage;

public interface TokenBucketStore {
    /**
     * Atomically attempts to consume exactly ONE token from the bucket
     * identified by {@code key}. If the bucket does not yet exist, it is
     * created with full {@code capacity} tokens.
     *
     * Refill logic:
     * newTokens = (now - lastRefillTime) * refillTokensPerSecond
     * tokens = min(capacity, tokens + newTokens)
     *
     * @param key                   unique bucket identifier (e.g. client/user ID)
     * @param capacity              maximum tokens the bucket can hold (burst size)
     * @param refillTokensPerSecond steady-state refill rate (tokens added per
     *                              second)
     * @return {@code true} if a token was consumed (request allowed);
     *         {@code false} if the bucket is empty (request denied)
     */
    boolean tryConsume(String key, int capacity, double refillTokensPerSecond);
}
