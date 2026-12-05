package com.example.LLDProjects.RateLimiter.V1;

import java.time.Clock;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

public class FixedWindowStrategy implements RateLimiterStrategy{
    private final RateLimitPolicy policy;
    private final Clock clock;
    private final ConcurrentHashMap<RequestKey, WindowState> states;
    public FixedWindowStrategy(RateLimitPolicy policy) {
        this.policy= policy;
        clock = Clock.systemUTC();
        states = new ConcurrentHashMap<>();
    }
    public FixedWindowStrategy(RateLimitPolicy policy, Clock clock){
        this.policy = policy;
        this.clock = clock;
        this.states = new ConcurrentHashMap<>();
    }
    private static class WindowState{
        long windowNumber;
        int requestCount;
        public WindowState(long windowNumber){
            this.windowNumber = windowNumber;
            this.requestCount = 0;
        }
    }
    @Override
    public RateLimitDecision tryAcquire(RequestKey key) {
        long currentTime = clock.millis();
        long windowSize = policy.windowSizeMills();
        long currentWindow = currentTime/windowSize;
        long windowEnd = (currentWindow+1)*windowSize;
        AtomicReference<RateLimitDecision> decision = new AtomicReference<>();
        states.compute(key, (k, ws) -> {
            //First window or window changed
            if(ws == null || ws.windowNumber != currentWindow){
                ws = new WindowState(currentWindow);
                states.put(key, ws);
            }
            //if new request results in greater count than limit
            if(ws.requestCount >= policy.GetMaxRequests()){
                decision.set(new RateLimitDecision(false, 0, windowEnd - currentTime));
                return ws;
            }
            //Allow request and increment counter
            ws.requestCount++;
            int remaining = policy.GetMaxRequests() - ws.requestCount;
            decision.set(new RateLimitDecision(true, remaining, 0));
            return ws;
        });
        return decision.get();
    }
}
