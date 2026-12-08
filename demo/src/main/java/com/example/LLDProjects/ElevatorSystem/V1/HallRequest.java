package com.example.LLDProjects.ElevatorSystem.V1;
//someone on floor calling for the elevator
public class HallRequest {
    private final int sourceFloor;
    private final Direction direction;
    public HallRequest(int sourceFloor, Direction direction) {
        this.sourceFloor = sourceFloor;
        this.direction = direction;
    }
    public int getSourceFloor(){
        return this.sourceFloor;
    }
    public Direction getDirection(){
        return this.direction;
    }
}
