package com.example.LLDProjects.ElevatorSystem.V1;

import java.util.List;

public class NearestElevatorStrategy implements DispatchStrategy{

    @Override
    public ElevatorCar selectElevator(List<ElevatorCar> elevators, HallRequest request) {
        ElevatorCar selectedElevator = null;
        long minCost = Long.MAX_VALUE;
        for(ElevatorCar car : elevators){
            if(car.getState() == ElevatorState.OUT_OF_SERVICE){
                continue;
            }
            long cost = CalculateCost(car, request);
            if(cost < minCost){
                selectedElevator = car;
                minCost = cost;
            }
            else if(cost ==  minCost && selectedElevator != null
                && car.getElevatorId().compareTo(car.getElevatorId()) < 0){
                    selectedElevator = car;
            }   
        }
        return selectedElevator;
    }
    public long CalculateCost(ElevatorCar elevator, HallRequest request){
        int currentFloor = elevator.getCurrentFloor();
        int requestedFloor = request.getSourceFloor();
        int distance = Math.abs(currentFloor - requestedFloor);
        //both are at same floor
        if(currentFloor == requestedFloor){
            return 0;
        }
        if(elevator.getState() == ElevatorState.IDLE){
            return distance;
        }

        Direction currentDir = elevator.getDirection();

        boolean movingInRequestedDirection =
            currentDir == request.getDirection();
        boolean requestIsAhead = (currentDir == Direction.UP && requestedFloor > currentFloor
            || currentDir == Direction.DOWN && requestedFloor < currentFloor);
        

        if(movingInRequestedDirection == requestIsAhead){
            return distance;
        }
        int buildingRange =
            elevator.getMaxFloor() - elevator.getMinFloor() + 1;

        return distance + buildingRange;
    }
    
}
