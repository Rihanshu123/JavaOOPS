package com.example.LLDProjects.ParkingLotSystem.V1;

import java.time.Instant;

public class PaymentResult {
    private final boolean successful;
    private final String transactionId;
    private final Instant paidAt;
    public PaymentResult(boolean successful,
        String transactionId,
        Instant paidAt) {
        this.successful = successful;
        this.transactionId = transactionId;
        this.paidAt = paidAt;
    }
    public static PaymentResult success(String transactionId, Instant paidAt){
        return new PaymentResult(true, transactionId, paidAt);
    }
    public static PaymentResult failure(){
        return new PaymentResult(false, null, null);
    }
    public boolean isSuccessful() {
        return successful;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public Instant getPaidAt() {
        return paidAt;
    }
}
