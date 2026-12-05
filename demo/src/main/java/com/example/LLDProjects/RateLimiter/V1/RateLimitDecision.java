package com.example.LLDProjects.RateLimiter.V1;

public class RateLimitDecision {
    private final boolean isAllowed;
    private final int remainingRequests;
    private final long retryAfterMillis;
    public RateLimitDecision(boolean isAllowed, int remainingRequests, long retryAfterMillis) {
        this.isAllowed = isAllowed;
        this.remainingRequests = remainingRequests;
        this.retryAfterMillis = retryAfterMillis;
    }
    public boolean isAllowed(){
        return isAllowed;
    }
    public int remainingRequests(){
        return remainingRequests;
    }
    public long retryAfterMillis(){
        return retryAfterMillis;
    }
}
