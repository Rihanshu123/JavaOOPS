package com.example.LLDProjects.RideSharingApp.V2;

public class Client {
    public static void main(String[] args) {
        Location loc1 = new Location(12.9716, 77.1234);
        Location loc2 =  new Location(12.9352, 77.2356);
        Location loc3 = new Location(13.0012, 78.9001);

        //Create vehicle
        Vehicle car = new Car("AB1234");
        Vehicle bike = new Bike("XY12345");
        //Create drivers
        Driver driver1 = new Driver("Alice", "alice123@gmail.com", loc1, car);
        Driver driver2 = new Driver("Ramesh", "ramesh1234@gmail.com", loc2, bike);

        //Create passangers
        Passanger passanger1 = new Passanger("JohnCena","john@gmail.com", loc3);
        Passanger passanger2 = new Passanger("Rahul","rahul@gmail.com", loc1);

        //RideMatchingSystem
        RideMatchingSystem rideMatchingSystem = new RideMatchingSystem();
        rideMatchingSystem.addDriver(driver1);
        rideMatchingSystem.addDriver(driver2);
        rideMatchingSystem.requestRide(passanger1, 10,new StandardFareStrategy());
        rideMatchingSystem.requestRide(passanger2, 15,new LuxuryFareStrategy());
        rideMatchingSystem.requestRide(passanger1, 10,new StandardFareStrategy());
    }
}
