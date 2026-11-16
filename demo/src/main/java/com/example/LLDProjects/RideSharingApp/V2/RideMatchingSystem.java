package com.example.LLDProjects.RideSharingApp.V2;

import java.util.ArrayList;
import java.util.List;
//Mediator between ride, driver and passanger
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

        availableDrivers.remove(nearestDriver);
        //passanger.notify("Ride scheduled succssfully " + nearestDriver.name);
        
        //Change the status of ride
        Ride ride = new Ride(passanger, nearestDriver, distance, fareStrategy);
        //Calc fare
        ride.calculateFare();

        passanger.notify("Ride scheduled with fare + Rs " +ride.getFare());
        nearestDriver.notify("You have a new ride request for "+ ride.getFare());

        //change the status of the ride
        ride.updateStatus(RideStatus.Ongoing);
        //Change the status of ride after ride is finished
        ride.updateStatus(RideStatus.Completed);
        
        availableDrivers.add(nearestDriver);
        return;
    }


    private Driver findNearestDriver(Location passangerLocation){
        Driver assignedDriver = null;
        double minDist = Double.MAX_VALUE;
        for(Driver driver : availableDrivers){
            double distance = driver.getLocation().calcDistance(passangerLocation);
            if(distance < minDist){
                minDist = distance;
                assignedDriver = driver;
            }
        }
        return assignedDriver;
    }
}
