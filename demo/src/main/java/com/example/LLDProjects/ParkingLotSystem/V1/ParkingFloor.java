package com.example.LLDProjects.ParkingLotSystem.V1;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class ParkingFloor {
    private final String floorId;
    //linked hashset to track order of elements in which order they appear
    private final Map<SpotType, LinkedHashSet<ParkingSpot>> availableSpots;
    private final Map<SpotType, Integer> totalcap;
    //Contains currently occupied spots.
    private final Map<String, ParkingSpot> occupiedSpots;
    private final Set<String> registeredSpotIds;
    public ParkingFloor(String floorId) {
        this.floorId = floorId;
        //Since SpotType is an enum, EnumMap is a natural fit. It's compact and efficient.
        availableSpots = new EnumMap<>(SpotType.class);
        totalcap = new EnumMap<>(SpotType.class);
        occupiedSpots = new HashMap<>();
        registeredSpotIds = new HashSet<>();
        for(SpotType type : SpotType.values()){
            availableSpots.put(type, new LinkedHashSet());
            totalcap.put(type, 0);
        }
    }

    public String getFloor(){
        return floorId;
    }
    public void addSpot(ParkingSpot spot){
        if(spot == null || !spot.isAvailable()){
            throw new IllegalArgumentException("Invalid parking spot.");
        }
        if(!registeredSpotIds.add(spot.getParkingSpotId())){
            throw new IllegalArgumentException("This spot id already exists.");
        }
        SpotType spotType = spot.getSpotType();
        availableSpots.get(spotType).add(spot);
        totalcap.put(spotType, totalcap.getOrDefault(spotType, 0) + 1);
    }

    public ParkingSpot findAvailableSpot(SpotType spot){
        LinkedHashSet<ParkingSpot> available = availableSpots.get(spot);
        if(available.isEmpty()){
            return null;
        }
        return available.iterator().next();
    }

    public void occupySpot(ParkingSpot spot, Vehicle vehicle){
        SpotType spotType = spot.getSpotType();
        LinkedHashSet<ParkingSpot> spots = availableSpots.get(spotType);
        if(!spots.contains(spot)){
            throw new IllegalArgumentException("Parking spot is not available on this floor.");
        }
        spot.parkVehicle(vehicle);
        spots.remove(spot);
        occupiedSpots.put(spot.getParkingSpotId(), spot);
    }

    public Vehicle releaseSpot(String spotId){
        ParkingSpot spot = occupiedSpots.remove(spotId);
        if(spot == null){
            throw new IllegalArgumentException("No occupied spot found with id: "+ spotId);
        }
        Vehicle vehicle = spot.unParkVehicle();
        availableSpots.get(spot.getSpotType()).add(spot);
        return vehicle;
    }

    public int getTotalCapacity(){
        return totalcap.values()
                .stream()
                .mapToInt(Integer::intValue)
                .sum();
    }

    public int getAvailableCapacity(){
        return availableSpots.values()
                .stream()
                .mapToInt(Set::size)
                .sum();
    }
    public int getOccupiedSpots(){
        return occupiedSpots.size();
    }
    public int getAvailableCount(SpotType type){
        return availableSpots.get(type).size();
    }
    public int getTotalCount(SpotType type){
        return totalcap.get(type);
    }
}
