package com.bikrantj.ratelimiter.client;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

import com.bikrantj.ratelimiter.service.RateLimitingService;
import com.bikrantj.ratelimiter.service.config.RateLimiterConfig;
import com.bikrantj.ratelimiter.service.config.RateLimiterType;

/**
 * Client Side Code using ratelimitingservice package.
 */
public class App {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Hello World!");

        RateLimitingService<UserTier> service = new RateLimitingService<>();
        // 5 tokens, 10 second window -> refills 0.5 tokens per second
        service.register(UserTier.FREE, RateLimiterType.TOKEN_BUCKET, new RateLimiterConfig(5, 10));

        User user = new User("1", UserTier.FREE);
        int numRequests = 10; // 1 user making 10 concurrent requests

        ExecutorService executor = Executors.newFixedThreadPool(numRequests);
        CountDownLatch startGate = new CountDownLatch(1); // Ensures all threads start together
        CountDownLatch endGate = new CountDownLatch(numRequests); // Ensures main waits for all

        AtomicInteger allowedCount = new AtomicInteger(0);
        AtomicInteger deniedCount = new AtomicInteger(0);

        System.out.println("Submitting " + numRequests + " concurrent requests for User " + user.getId() + "...\n");

        for (int i = 0; i < numRequests; i++) {
            final int requestNumber = i;

            executor.submit(() -> {
                try {
                    startGate.await(); // Block until the starting gun fires

                    boolean allowed = service.allow(user.getTier(), user.getId());

                    if (allowed) {
                        System.out.println("Request: " + requestNumber + " ALLOWED");
                        allowedCount.incrementAndGet();
                    }

                    else {

                        System.out.println("Request: " + requestNumber + " REJECTED");
                        deniedCount.incrementAndGet();
                    }

                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    endGate.countDown();
                }
            });
        }

        // Fire the starting gun!
        startGate.countDown();
        endGate.await(); // Wait for all concurrent requests to finish
        executor.shutdown();

        System.out.println("--- Concurrent Burst Summary ---");
        System.out.println("Total Allowed: " + allowedCount.get() + " (Expected: 5)");
        System.out.println("Total Denied : " + deniedCount.get() + " (Expected: 5)");

        System.out.println("\n--- Phase 2: Waiting 2 seconds for tokens to refill ---");
        Thread.sleep(2000);

        System.out.printf("After 2s wait → %s%n", service.allow(user.getTier(), user.getId()) ? "ALLOWED" : "DENIED");
        System.out.printf("After 2s wait immediately → %s%n",
                service.allow(user.getTier(), user.getId()) ? "ALLOWED" : "DENIED");
    }
}
