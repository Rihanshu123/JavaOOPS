package com.example.BehaviouralPattern.StatePattern.Solution;

public class Walking implements TransportationMode{

    @Override
    public int calcETA() {
        System.out.println("Calculating walking ETA");
        return 30;
    }

    @Override
    public String GetDirection() {
        return "Direction for walking.";
    }

}
