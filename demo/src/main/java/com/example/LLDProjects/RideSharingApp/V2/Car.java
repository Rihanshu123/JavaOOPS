package com.example.LLDProjects.RideSharingApp.V2;

public class Car extends Vehicle{
    public Car(String numberPlate){
        super(numberPlate);
    }
    @Override
    public double getFarePerKm() {
        return 20;
    }
    
}
 