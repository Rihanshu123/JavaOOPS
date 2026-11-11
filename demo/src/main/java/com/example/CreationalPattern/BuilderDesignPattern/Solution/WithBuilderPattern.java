package com.example.CreationalPattern.BuilderDesignPattern.Solution;

public class WithBuilderPattern {
    public static void main(String[] args) {
        House house = new House.HouseBuilder("Concrete", "Wooden", "Tile") //mandatory ones
                                .setGarden(true) //optional ones //should return house builder
                                .setSwimmingPool(true)
                                .setGarage(false)
                                .build(); //last method

        System.out.println(house);
    }
}
