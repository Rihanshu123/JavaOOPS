package com.example.LLDProjects.ElevatorSystem.V1;


import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ElevatorController {
    private final int minFloor;
    private final int maxFloor;
    private final Map<String, ElevatorCar> elevators;
    private final DispatchStrategy strategy;
    public ElevatorController(int minFloor, int maxFloor, DispatchStrategy strategy) {
        this.minFloor = minFloor;
        this.maxFloor = maxFloor;
        this.strategy = strategy;
        elevators = new LinkedHashMap<>();
    }

    public void addElevator(ElevatorCar elevatorCar){
        //we can also check if min and max floor of elevators match or not.
        if(elevators.containsKey(elevatorCar.getElevatorId())){
            throw new IllegalArgumentException("Elevator already added.");
        }
        elevators.put(elevatorCar.getElevatorId(), elevatorCar);
    }

    //External button request
    public ElevatorCar dispatchElevatorForRequest(HallRequest request){
        int requestedFloor = request.getSourceFloor();
        validateFloor(requestedFloor);
        List<ElevatorCar> list = new ArrayList<>(elevators.values());


        ElevatorCar car = strategy.selectElevator(list, request);
        if(car == null) throw new IllegalArgumentException("No available elevator");
        car.requestFloor(requestedFloor);
        return car;
    }

    //Internal request
    public void requestDestination(String elevatorId, int destinationFloor){
        validateFloor(destinationFloor);
        ElevatorCar elevator = elevators.get(elevatorId);
        elevator.requestFloor(destinationFloor);
    } 

    public void stepAllElevators(){
        for(ElevatorCar car : elevators.values()){
            car.step();
        }
    }

    private void validateFloor(int floor) {

        if (floor < minFloor || floor > maxFloor) {
            throw new IllegalArgumentException(
                "Invalid floor: " + floor
            );
        }
    }

    public ElevatorCar getElevator(String elevatorId){
        return elevators.get(elevatorId);
    }

    public Collection<ElevatorCar> getAllElevators(){
        return Collections.unmodifiableCollection(elevators.values());
    }
}
