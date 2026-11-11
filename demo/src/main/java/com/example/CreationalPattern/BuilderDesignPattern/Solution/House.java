package com.example.CreationalPattern.BuilderDesignPattern.Solution;

public class House {
    private String foundation;
    private String strucutre;
    private String roof;
    private boolean hasGarage;
    private boolean hasSwimmingPool;
    private boolean hasGarden;

    //Constructor
    public House(HouseBuilder builder) {
        this.foundation = builder.foundation;
        this.strucutre = builder.strucutre;
        this.roof = builder.roof;
        this.hasGarage = builder.hasGarage;
        this.hasGarden = builder.hasGarden;
        this.hasSwimmingPool = builder.hasSwimmingPool;
    }

    @Override 
    public String toString(){
        return "House" + foundation + strucutre + roof + hasGarage;
    }

    public static class HouseBuilder{
        private String foundation;
        private String strucutre;
        private String roof;
        private boolean hasGarage;
        private boolean hasSwimmingPool;
        private boolean hasGarden;

        public HouseBuilder(String foundation, String structure, String roof){
            this.foundation = foundation;
            this.strucutre = structure;
            this.roof = roof;
        }

        public HouseBuilder setGarden(boolean hasGarden){
            this.hasGarden = hasGarden;
            return this;
        }
        public HouseBuilder setSwimmingPool(boolean hasSwimmingPool){
            this.hasSwimmingPool = hasSwimmingPool;
            return this;
        }
        public HouseBuilder setGarage(boolean hasGarage){
            this.hasGarage = hasGarage;
            return this;
        }
        public House build(){
            return new House(this);
        }
    }
}