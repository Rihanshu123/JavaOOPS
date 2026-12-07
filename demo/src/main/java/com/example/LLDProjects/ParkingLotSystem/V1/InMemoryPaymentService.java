package com.example.LLDProjects.ParkingLotSystem.V1;

import java.math.BigDecimal;
import java.time.Clock;
import java.util.UUID;

public class InMemoryPaymentService implements PaymentService{
    private final Clock clock;
    public InMemoryPaymentService(Clock clock) {
        this.clock = clock;
    }
    @Override
    public PaymentResult payment(String ticketId, BigDecimal amount) {
         if (amount == null || amount.signum() < 0) {
            return PaymentResult.failure();
        }

        // Simulating a successful payment gateway response.
        String transactionId = UUID.randomUUID().toString();

        return PaymentResult.success(
            transactionId,
            clock.instant()
        );
    }
    
}
