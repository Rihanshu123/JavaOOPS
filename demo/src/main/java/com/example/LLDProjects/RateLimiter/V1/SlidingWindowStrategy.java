package com.example.LLDProjects.RateLimiter.V1;

import java.time.Clock;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

public class SlidingWindowStrategy implements RateLimiterStrategy{
    private final RateLimitPolicy policy;
    private final Clock clock;
    private final ConcurrentHashMap<RequestKey, Deque<Long>> states;
    public SlidingWindowStrategy(RateLimitPolicy policy, Clock clock) {
        this.policy = policy;
        this.clock = clock;
        this.states = new ConcurrentHashMap<>();
    }
    @Override
    public RateLimitDecision tryAcquire(RequestKey key) {
        long currentTime = clock.millis();
        long windowSize = policy.windowSizeMills();
        long windowStart = currentTime - windowSize;
        AtomicReference<RateLimitDecision> decision = new AtomicReference<>();

        states.compute(key, (k, timestamps) -> {
            //resource coming first time so initialise a new deque
            if(timestamps == null){
                timestamps = new ArrayDeque<>();
            }
            //remove expired entries from deque
            while(!timestamps.isEmpty() && timestamps.peekFirst() <= windowStart){
                timestamps.pollFirst();
            }
            //check if requests limit has been reached
            if(timestamps.size() >= policy.GetMaxRequests()){
                long retryAfter = timestamps.peekFirst() + windowSize - currentTime;
                decision.set(new RateLimitDecision(false, 0, retryAfter));
                return timestamps;
            }
            //Allow request and its timestamp
            timestamps.offerLast(currentTime);
            int remainingReq = policy.GetMaxRequests() - timestamps.size();
            decision.set(new RateLimitDecision(true, remainingReq, 0));
            return timestamps;
        });
        return decision.get();
    }

}
