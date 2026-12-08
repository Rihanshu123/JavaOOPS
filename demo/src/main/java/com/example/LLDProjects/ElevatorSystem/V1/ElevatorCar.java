package com.example.LLDProjects.ElevatorSystem.V1;

import java.util.Collections;
import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public class ElevatorCar {
    private final String elevatorId;
    private final int minFloor;
    private final int maxFloor;

    private int currentFloor;
    private Direction direction;
    private ElevatorState elevatorState;

    private final TreeSet<Integer> upStops;
    private final TreeSet<Integer> downStops;
    public ElevatorCar(String elevatorId, int minFloor, int maxFloor, int initialFloor) {
        this.elevatorId = elevatorId;
        this.minFloor = minFloor;
        this.maxFloor = maxFloor;
        this.currentFloor = initialFloor;
        this.direction = Direction.IDLE;
        this.elevatorState = ElevatorState.IDLE;
        this.upStops = new TreeSet<>();
        this.downStops =  new TreeSet<>(Comparator.reverseOrder());
    }

    public void requestFloor(int destinationFloor){
        validateFloor(destinationFloor);
        if(elevatorState == ElevatorState.OUT_OF_SERVICE){
            throw new IllegalStateException("This service is out of order.");
        }
        if(destinationFloor == currentFloor){
            elevatorState = ElevatorState.DOORS_OPEN;
            return;
        }
        if(direction == Direction.IDLE){
            if(destinationFloor > currentFloor){
                direction =Direction.UP;
            }
            else{
                direction = Direction.DOWN;
            }
        }
        //add destination according to direction
        if(direction == Direction.UP){
            if(destinationFloor > currentFloor){
                upStops.add(destinationFloor);
            }
            else{
                downStops.add(destinationFloor);
            }
        }
        else{
            if (destinationFloor < currentFloor) {
                downStops.add(destinationFloor);
            } else {
                upStops.add(destinationFloor);
            }
        }
        if(elevatorState != ElevatorState.DOORS_OPEN){
            elevatorState = ElevatorState.MOVING;
        }
    }

    //Move the elevator by one floor per simulation
    public void step(){
        if(elevatorState == ElevatorState.OUT_OF_SERVICE){
            return;
        }
        if(elevatorState == ElevatorState.DOORS_OPEN){
            closeDoors();
            return;
        }
        if(upStops.isEmpty() && downStops.isEmpty()){
            direction = Direction.IDLE;
            elevatorState = ElevatorState.IDLE;
            return;
        }
        // Decide direction if currently idle.
        if(direction == Direction.IDLE){
            if(!upStops.isEmpty()){
                direction = Direction.UP;
            }
            else{
                direction = Direction.DOWN;
            }
        }
        // LOOK: Reverse direction when no stops remain ahead.
        if(direction == Direction.UP && upStops.isEmpty()){
            direction = Direction.DOWN;
        }
        if(direction == Direction.DOWN && downStops.isEmpty()){
            direction =Direction.UP;
        }
        //Move upwards
        if(direction == Direction.UP){
            if(currentFloor < maxFloor){
                currentFloor++;
            }
            if(upStops.remove(currentFloor))
            {
                elevatorState = ElevatorState.DOORS_OPEN;
            }
            else{
                elevatorState = ElevatorState.MOVING;
            }
        }
        //Move downwards
        if(direction == Direction.DOWN){
            if(currentFloor > minFloor){
                currentFloor--;
            }
            if(downStops.remove(currentFloor)){
                elevatorState = ElevatorState.DOORS_OPEN;
            }
            else{
                elevatorState = ElevatorState.MOVING;
            }
        }
    } 

    private void closeDoors(){
        if(upStops.isEmpty() && downStops.isEmpty()){
            direction = Direction.IDLE;
            elevatorState = ElevatorState.IDLE;
        }
        else{
            if(direction == Direction.UP && upStops.isEmpty()){
                direction = Direction.DOWN;
            }
            if(direction == Direction.DOWN && downStops.isEmpty()){
                direction = Direction.UP;
            }
            elevatorState = ElevatorState.MOVING;
        }
    }
    private void validateFloor(int floor) {

        if (floor < minFloor || floor > maxFloor) {
            throw new IllegalArgumentException(
                "Invalid destination floor: " + floor
            );
        }
    }

    public String getElevatorId() {
        return elevatorId;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    public Direction getDirection() {
        return direction;
    }

    public ElevatorState getState() {
        return elevatorState;
    }

    public Set<Integer> getUpStops() {
        return Collections.unmodifiableSet(upStops);
    }

    public Set<Integer> getDownStops() {
        return Collections.unmodifiableSet(downStops);
    }

    public int getMaxFloor(){
        return maxFloor;
    }

    public int getMinFloor(){
        return minFloor;
    }
}
