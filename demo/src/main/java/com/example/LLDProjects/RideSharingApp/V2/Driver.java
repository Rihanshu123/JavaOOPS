package com.example.LLDProjects.RideSharingApp.V2;

import com.example.LLDProjects.RideSharingApp.V1.Vehicle;

public class Driver extends User{
    private Vehicle vehicle;
    public Driver(String name, String email, Location location, Vehicle vehicle){
        super(name, email, location);
        this.vehicle = vehicle;
    }
    public Vehicle getVehicle(){
        return vehicle;
    }
    @Override
    public void notify(String msg) {
        System.out.println(msg);
    }

}
