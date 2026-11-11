package com.example.CreationalPattern.BuilderDesignPattern.Problem;

public class House {
    private String foundation;
    private String strucutre;
    private String roof;
    private boolean hasGarage;
    private boolean hasSwimmingPool;
    private boolean hasGarden;

    //Constructor
    public House(String foundation, String strucutre, String roof, boolean hasGarage, boolean hasGarden) {
        this.foundation = foundation;
        this.strucutre = strucutre;
        this.roof = roof;
        this.hasGarage = false;
        this.hasGarden = hasGarden;
    }

    @Override 
    public String toString(){
        return "House" + foundation + strucutre + roof + hasGarage;
    }
}


