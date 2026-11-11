package com.example.BehaviouralPattern.StatePattern.Problem;

enum TransportationMode{
    Walking, Cycling, Car, Train
}
public class DirectionService {
    private TransportationMode mode;
    public DirectionService(TransportationMode mode){
        this.mode = mode;
    }
    public void SetMode(TransportationMode mode){
        this.mode= mode;
    }
    //Method to calculate ETA based on transporation mode
    public int GetETA(){
        switch(mode){
            case Walking:
                System.out.println("Calc ETA for walking");
                return 10;
            case Cycling:
                System.out.println("Calc ETA for cycling");
                return 5;
            case Train:
                System.out.println("Calc ETA for train");
                return 2;
            case Car:
                System.out.println("Calc ETA for car");
                return 1;
            default:
                throw new IllegalArgumentException("Unknown mode");
        }
    }
    public String GetDirections(){
        switch(mode){
            case Walking:
                System.out.println("Calc Direction for walking");
                return "Direction for walking head north for 20 mts.";
            case Cycling:
                System.out.println("Calc Direction for cycling");
                return "Direction for walking head north for 10 mts.";
            case Train:
                System.out.println("Calc Direction for train");
                return "Direction for walking head north for 5 mts.";
            case Car:
                System.out.println("Calc Direction for car");
                return "Direction for walking head north for 2 mts.";
            default:
                throw new IllegalArgumentException("Unknown mode");
        }
    }
}
