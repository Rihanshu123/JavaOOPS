package com.example.LLDProjects.ParkingLotSystem.V1;

import java.util.Arrays;
import java.util.List;

public class BestFitSpotAllocationStrategy implements  SpotAllocationStrategy{

    @Override
    public ParkingSpot findSpot(ParkingFloor floor, Vehicle vehicle) {
        List<SpotType> spots = getPreferenceOrder(vehicle.getType());
        for(SpotType spot : spots){
            ParkingSpot pSpot = floor.findAvailableSpot(spot);
            if(pSpot != null && pSpot.canFit(vehicle)){
                return pSpot;
            }
        }
        return null;
    }
    private List<SpotType> getPreferenceOrder(VehicleType vehicle){
        switch(vehicle){
            case MOTORCYCLE:
                return Arrays.asList(SpotType.MOTORCYCLE, SpotType.COMPACT, SpotType.LARGE);
            case CAR:
                return Arrays.asList(SpotType.COMPACT, SpotType.LARGE);
            case TRUCK:
                return Arrays.asList(SpotType.LARGE);
            default:
                throw new IllegalArgumentException(
                    "Unsupported vehicle type"
                );
        }
    }    
}
