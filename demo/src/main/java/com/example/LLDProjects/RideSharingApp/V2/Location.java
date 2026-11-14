package com.example.LLDProjects.RideSharingApp.V2;

public class Location {
    private double latitude;
    private double longitude;
    public Location(double latitude, double longitude) {
        this.latitude = latitude;
        this.longitude  = longitude;
    }
    public double getLatitude(){
        return latitude;
    }
    public double getLongitude(){
        return longitude;
    }
    public double calcDistance(Location two){
        //Euclidean dist
        double dx = this.getLatitude()  - two.getLatitude();
        double dy = this.getLongitude() - two.getLongitude();
        return Math.sqrt(dx*dx + dy*dy);
        //Haversine Formula(Two points on sphere)
    }
}
