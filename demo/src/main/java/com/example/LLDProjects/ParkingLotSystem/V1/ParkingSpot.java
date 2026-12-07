package com.example.LLDProjects.ParkingLotSystem.V1;

public class ParkingSpot {
    private final String parkingSpotId;
    private final SpotType spotType;
    private Vehicle parkedVehicle;
    public ParkingSpot(String parkingSpotId, SpotType spotType) {
        this.parkingSpotId = parkingSpotId;
        this.spotType = spotType;
    }
    public String getParkingSpotId(){
        return parkingSpotId;
    }
    public SpotType getSpotType(){
        return spotType;
    }
    public boolean isAvailable(){
        return parkedVehicle == null;
    }
    public boolean canFit(Vehicle vehicle){
        if(vehicle == null) return false;
        VehicleType type = vehicle.getType();
        switch (type) {
            case MOTORCYCLE:
                return true;
            case CAR:
                return spotType == SpotType.COMPACT || spotType == SpotType.LARGE;
            case TRUCK:
                return spotType == SpotType.LARGE;
            default:
                return false;
        }
    }
    public void parkVehicle(Vehicle vehicle){
        if(!isAvailable()){
            throw new IllegalArgumentException("Parking spot is occupied.");
        }
        if(!canFit(vehicle)){
            throw new IllegalArgumentException("This vehicle cannot be fitted in this parking spot.");
        }
        this.parkedVehicle = vehicle;
    }
    public Vehicle unParkVehicle(){
        if(isAvailable()){
            throw new IllegalArgumentException("Parking spot is already empty."); 
        }
        Vehicle vehicle = this.parkedVehicle;
        this.parkedVehicle = null;
        return vehicle;
    }
}
