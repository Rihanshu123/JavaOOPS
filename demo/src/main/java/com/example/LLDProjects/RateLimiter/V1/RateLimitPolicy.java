package com.example.LLDProjects.RateLimiter.V1;

public class RateLimitPolicy {
    private final int maxRequests;
    private final long windowSizeMills;
    public RateLimitPolicy(int maxRequests, long windowSizeMills) {
        if (maxRequests <= 0 || windowSizeMills <= 0) {
            throw new IllegalArgumentException("Invalid rate limit policy");
        }
        this.maxRequests = maxRequests;
        this.windowSizeMills = windowSizeMills;
    }
    public int GetMaxRequests(){
        return maxRequests;
    }
    public long windowSizeMills(){
        return windowSizeMills;
    }
}
