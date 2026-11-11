package com.example.BehaviouralPattern.StatePattern.Problem;

public class WithoutStatePattern {
    public static void main(String[] args) {
        DirectionService directionService = new DirectionService(TransportationMode.Train);
        directionService.SetMode(TransportationMode.Cycling);
        directionService.GetETA();
        System.out.println(directionService.GetDirections());
    }
    //There is a lot of tight coupling 
}
