package com.example.LLDProjects.RideSharingApp.V2;

public abstract class Vehicle {
    protected String numberPlate;
    public Vehicle(String numberPlate) {
        this.numberPlate =  numberPlate;
    }
    public abstract double getFarePerKm();
}
