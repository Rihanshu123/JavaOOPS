package com.example.LLDProjects.RideSharingApp.V2;

enum RideStatus{
    Scheduled, Ongoing, Completed;
}

public class Ride {
    private Passanger passanger;
    private Driver driver;
    private double distance;
    private FareStrategy fareStrategy;
    private double fare;
    private RideStatus status;
    public Ride(Passanger passanger, Driver driver, double distance, FareStrategy fareStrategy) {
        this.passanger = passanger;
        this.driver = driver;
        this.distance = distance;
        this.fareStrategy = fareStrategy;
        this.status = RideStatus.Scheduled;
    }

    public void calculateFare(){
        this.fare =  fareStrategy.calcFare(driver.getVehicle(), distance);
    }

    public void updateStatus(RideStatus status){
        this.status = status;
        notifyUsers(status);
    }
    private void notifyUsers(RideStatus status){
        passanger.notify("Your ride is "+ status);
        driver.notify("Ride status "+ status);
    }
    public double getFare(){
        return fare;
    }
}
