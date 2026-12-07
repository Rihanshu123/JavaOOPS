package com.example.LLDProjects.ParkingLotSystem.V1;

public class Vehicle {
    //We are making both properties final because a vehicle's registration number and type should not change after its creation
    private final VehicleType vehicleType;
    private final String registrationNumber;
    public Vehicle(VehicleType vehicleType, String registrationNumber) {
        this.vehicleType = vehicleType;
        this.registrationNumber = registrationNumber;
    }
    public VehicleType getType(){
        return vehicleType;
    }
    public String getRegistrationNumber(){
        return registrationNumber;
    }
}
