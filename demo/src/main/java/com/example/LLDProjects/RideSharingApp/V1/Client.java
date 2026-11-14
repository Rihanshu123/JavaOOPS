package com.example.LLDProjects.RideSharingApp.V1;

public class Client {
    public static void main(String[] args) {
        Location loc1 = new Location(12.9716, 77.1234);
        Location loc2 =  new Location(12.9352, 77.2356);
        Location loc3 = new Location(13.0012, 78.9001);

        //Create vehicle
        Vehicle car = new Vehicle("AB1234", "Car");
        Vehicle bike = new Vehicle("XY12345", "Bike");
        //Create drivers
        Driver driver1 = new Driver("Alice", car, loc2);
        Driver driver2 = new Driver("Ramesh", bike, loc1);

        //Create passangers
        Passanger passanger1 = new Passanger("JohnCena", loc3);
        Passanger passanger2 = new Passanger("Rahul", loc1);

        RideSharingAppService app = new RideSharingAppService();
        app.addDriver(driver1);
        app.addDriver(driver2);
        app.addPassanger(passanger1);
        app.addPassanger(passanger2);

        //Book the ride
        app.BookRide(passanger1, 10);
        app.BookRide(passanger2, 20);
        app.BookRide(passanger2, 20);
    }
}
