package com.example.LLDProjects.ParkingLotSystem.V1;

public interface SpotAllocationStrategy {
    ParkingSpot findSpot(ParkingFloor floor, Vehicle vehicle);
}
