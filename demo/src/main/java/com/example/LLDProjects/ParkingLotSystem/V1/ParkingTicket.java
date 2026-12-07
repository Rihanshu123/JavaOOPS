package com.example.LLDProjects.ParkingLotSystem.V1;

import java.time.Instant;
import java.util.UUID;

public class ParkingTicket {
    private final String ticketId;
    private final String parkingLotId;
    private final Vehicle vehicle;
    private final String floorId;
    private final String spotId;
    private final Instant entryTime;

    public ParkingTicket(
        String parkingLotId,
        Vehicle vehicle,
        String floorId,
        String spotId,
        Instant entryTime
    ) {

        this.ticketId = UUID.randomUUID().toString();
        this.parkingLotId = parkingLotId;
        this.vehicle = vehicle;
        this.floorId = floorId;
        this.spotId = spotId;
        this.entryTime = entryTime;
    }

    public String getTicketId() {
        return ticketId;
    }

    public String getParkingLotId() {
        return parkingLotId;
    }

    public Vehicle getVehicle() {
        return vehicle;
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
}
