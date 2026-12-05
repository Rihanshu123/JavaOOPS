package com.example.LLDProjects.RateLimiter.V1;

public interface RateLimiterStrategy {
    public RateLimitDecision tryAcquire(RequestKey key);
}
