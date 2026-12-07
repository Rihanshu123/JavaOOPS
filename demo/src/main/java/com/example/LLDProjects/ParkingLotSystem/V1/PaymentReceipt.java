package com.example.LLDProjects.ParkingLotSystem.V1;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;

public class PaymentReceipt {
    private final String ticketId;
    private final String transactionId;

    private final String vehicleNumber;
    private final String floorId;
    private final String spotId;

    private final Instant entryTime;
    private final Instant exitTime;

    private final Duration parkingDuration;

    private final BigDecimal amountPaid;

    public PaymentReceipt(
        String ticketId,
        String transactionId,
        String vehicleNumber,
        String floorId,
        String spotId,
        Instant entryTime,
        Instant exitTime,
        BigDecimal amountPaid
    ) {

        this.ticketId = ticketId;
        this.transactionId = transactionId;
        this.vehicleNumber = vehicleNumber;
        this.floorId = floorId;
        this.spotId = spotId;
        this.entryTime = entryTime;
        this.exitTime = exitTime;
        this.parkingDuration =
            Duration.between(entryTime, exitTime);
        this.amountPaid = amountPaid;
    }

    public String getTicketId() {
        return ticketId;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getFloorId() {
        return floorId;
    }

    public String getSpotId() {
        return spotId;
    }

    public Instant getEntryTime() {
        return entryTime;
    }

    public Instant getExitTime() {
        return exitTime;
    }

    public Duration getParkingDuration() {
        return parkingDuration;
    }

    public BigDecimal getAmountPaid() {
        return amountPaid;
    }
}
