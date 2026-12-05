package com.example.LLDProjects.RateLimiter.V1;

public class Main {
    public static void main(String[] args) {
        // RateLimitPolicy policy = new RateLimitPolicy(3, 10000);
        // FixedWindowStrategy fixedWindowStrategy = new FixedWindowStrategy(policy);
        // RequestKey clientA = new RequestKey("123","/get/orders/id");
        // for(int i=1;i<=5;i++){
        //     RateLimitDecision result = fixedWindowStrategy.tryAcquire(clientA);
        //     System.out.println("Request "+ i + 
        //     " Allowed" + result.isAllowed() +
        //     " Remaining" + result.remainingRequests() +
        //     " Retry after" + result.retryAfterMillis());
        // }
        RateLimiter rateLimiter = new RateLimiter();
        //Order resource
        rateLimiter.registerResource("/api/orders", new FixedWindowStrategy(new RateLimitPolicy(3,10000)));
        //Payment resource
        rateLimiter.registerResource("/api/payments",new FixedWindowStrategy(new RateLimitPolicy(4,10000)));

         for (int i = 1; i <= 4; i++) {

            RateLimitDecision result =
                rateLimiter.isAllowed("client-1", "/api/orders");

            System.out.println(
                "Request " + i +
                " | Allowed: " + result.isAllowed() +
                " | Remaining: " + result.remainingRequests()
            );
        }

        // Test payments
        System.out.println("\nPAYMENT REQUESTS");

        for (int i = 1; i <= 6; i++) {

            RateLimitDecision result =
                rateLimiter.isAllowed("client-1", "/api/payments");

            System.out.println(
                "Request " + i +
                " | Allowed: " + result.isAllowed() +
                " | Remaining: " + result.remainingRequests()
            );
        }
    }
}
