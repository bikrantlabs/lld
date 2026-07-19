package com.bikrantj.ratelimiter.service.storage;

// The storage for fixed window limiter.
public interface CounterStore {
    long incrementAndGet(String id, int ttlSeconds);

    long get(String key);
}
