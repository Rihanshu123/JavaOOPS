package com.example.LLDProjects.RateLimiter.V1;

import java.util.HashMap;
import java.util.Map;

public class RateLimiter {
    private final Map<String, RateLimiterStrategy> strategies;
    public RateLimiter() {
        strategies = new HashMap<>();
    }
    public void registerResource(String resourceId, RateLimiterStrategy strategy){
        if (resourceId == null || resourceId.isBlank()
                || strategy == null) {
            throw new IllegalArgumentException("Invalid configuration");
        }

        if (strategies.containsKey(resourceId)) {
            throw new IllegalArgumentException(
                "Resource already registered"
            );
        }

        strategies.put(resourceId, strategy);
    }
    public RateLimitDecision isAllowed(String clientId, String resourceId){
        RateLimiterStrategy strategy = strategies.get(resourceId);

        if (strategy == null) {
            throw new IllegalArgumentException(
                "No rate limit configuration for resource: " + resourceId
            );
        }

        RequestKey key = new RequestKey(clientId, resourceId);

        return strategy.tryAcquire(key);
    }
}
