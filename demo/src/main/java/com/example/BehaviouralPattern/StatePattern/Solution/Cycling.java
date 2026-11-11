package com.example.BehaviouralPattern.StatePattern.Solution;

public class Cycling implements TransportationMode{
    @Override
    public int calcETA() {
        System.out.println("Calculating cycling ETA");
        return 30;
    }

    @Override
    public String GetDirection() {
        return "Direction for cycling.";
    }
}
