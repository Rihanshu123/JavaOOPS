package com.example.LLDProjects.RideSharingApp.V2;

import java.util.ArrayList;
import java.util.List;

public class RideMatchingSystem {
    private List<Driver> availableDrivers = new ArrayList<>();
    public void addDriver(Driver driver){
        availableDrivers.add(driver);
    }
    public void requestRide(Passanger passanger, double distance, FareStrategy fareStrategy){
        //base case
        if(availableDrivers.isEmpty()){
            //mechanism to notify the passanger
            passanger.notify("No drivers are available");
            return;
        }
        //find the nearest driver available
        Driver nearestDriver = findNearestDriver(passanger.getLocation());
        passanger.notify("Ride scheduled succssfully " + nearestDriver.name);
        return;
    }
    private Driver findNearestDriver(Location passangerLocation){
        Driver assignedDriver = null;
        double minDist = Double.MAX_VALUE;
        for(Driver driver : availableDrivers){
            double distance = driver.getLocation().calcDistance(passangerLocation);
            if(distance < minDist){
                distance = minDist;
                assignedDriver = driver;
            }
        }
        return assignedDriver;
    }
}
