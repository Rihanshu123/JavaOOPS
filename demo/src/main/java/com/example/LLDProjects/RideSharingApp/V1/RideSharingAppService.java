package com.example.LLDProjects.RideSharingApp.V1;

import java.util.ArrayList;
import java.util.List;

public class RideSharingAppService {
    //Matching service
    private List<Driver> drivers = new ArrayList<>();
    private List<Passanger> passangers = new ArrayList<>();

    //Methods to add drivers and passangers to system
    public void addDriver(Driver driver){
        drivers.add(driver);
    }
    public void addPassanger(Passanger passanger){
        passangers.add(passanger);
    }

    //Booking ride
    public void BookRide(Passanger passanger, double distance){
        //corner case
        if(drivers.isEmpty()){
            System.out.println("No drivers are available for " + passanger.name);
            return;
        }
        //Hard-coded assignment logic 
        //find nearest driver
        //O(n) brute force
        Driver assignedDriver = null;
        Double minDistance = Double.MAX_VALUE;
        for(Driver driver : drivers){
            double currDriverDistance = calcDistance(passanger.location, driver.getLocation());
            if(currDriverDistance < minDistance){
                minDistance = currDriverDistance;
                assignedDriver = driver;
            }
        }

        //Fare calculation
        double expectedFare = calcFare(assignedDriver.getVehicle(), distance);

        //Track the driver state - Booked/Available

        //Show the driver and fare to passanger
        System.out.println("Ride booked for "+ passanger.name + "with driver "+ assignedDriver.getName() + " for a fare of "+ expectedFare);
        System.out.println("Driver is on the way "+ assignedDriver.getName());
    }
    private double calcFare(Vehicle vehicle, double distance){
        if(vehicle.type.equals("Car")){
            return distance*20;
        }
        else if(vehicle.type.equals("Bike")){
            return distance*10;
        }
        else{
            return distance*8;
        }
    }
    private double calcDistance(Location one, Location two){
        //Euclidean dist
        double dx = one.getLatitude()  - two.getLatitude();
        double dy = one.getLongitude() - two.getLongitude();
        return Math.sqrt(dx*dx + dy*dy);
        //Haversine Formula(Two points on sphere)
    }
}
