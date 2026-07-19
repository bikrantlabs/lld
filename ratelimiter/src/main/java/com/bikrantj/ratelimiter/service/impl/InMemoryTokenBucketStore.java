package com.bikrantj.ratelimiter.service.impl;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import com.bikrantj.ratelimiter.service.storage.TokenBucketStore;

public class InMemoryTokenBucketStore implements TokenBucketStore {

    private static final class Bucket {
        private double tokens; // current available tokens (double for fractional refill)
        private long lastRefillTimeNanos; // last time tokens were refilled (nanoseconds)

        Bucket(double tokens, long lastRefillTimeNanos) {
            this.tokens = tokens;
            this.lastRefillTimeNanos = lastRefillTimeNanos;
        }
    }

    private final ConcurrentMap<String, Bucket> buckets = new ConcurrentHashMap<>();

    @Override
    public boolean tryConsume(String key, int capacity, double refillTokensPerSecond) {
        long now = System.nanoTime();
        final boolean[] allowed = { false };

        // Compute the key, value for the provided key.
        // Something like: bucket = this.buckets.get(key), then do process on that
        // bucket.
        this.buckets.compute(key, (k, bucket) -> {
            if (bucket == null) {
                bucket = new Bucket(capacity, now);
            } else {
                // Refill:
                long elapsedNanos = now - bucket.lastRefillTimeNanos;
                double elapsedSeconds = elapsedNanos / 1_000_000_000.0;
                double refilled = elapsedSeconds * refillTokensPerSecond;

                bucket.tokens = Math.min(capacity, bucket.tokens + refilled);
                bucket.lastRefillTimeNanos = now;
            }
            // Try to consume on token
            if (bucket.tokens >= 1.0) {
                bucket.tokens -= 1.0;
                allowed[0] = true;
            }
            return bucket;
        });

        return allowed[0];
    }

}
