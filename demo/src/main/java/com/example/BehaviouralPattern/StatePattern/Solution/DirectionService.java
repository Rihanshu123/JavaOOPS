package com.example.BehaviouralPattern.StatePattern.Solution;

public class DirectionService {
    TransportationMode transportationMode;
    DirectionService(TransportationMode transportationMode){
        this.transportationMode= transportationMode;
    }
    public void setTransportationMode(TransportationMode mode){
        this.transportationMode = mode;
    }
    public int getETA(){
        return transportationMode.calcETA();
    }
    public String GetDirection(){
        return transportationMode.GetDirection();
    }
}
