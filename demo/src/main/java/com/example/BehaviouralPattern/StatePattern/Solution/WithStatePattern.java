package com.example.BehaviouralPattern.StatePattern.Solution;

public class WithStatePattern {
    public static void main(String[] args) {
        DirectionService directionService = new DirectionService(new Cycling());
        directionService.setTransportationMode(new Cycling());
        System.out.println(directionService.GetDirection());
        System.out.println("Direction :" + directionService.GetDirection());
    }
}
