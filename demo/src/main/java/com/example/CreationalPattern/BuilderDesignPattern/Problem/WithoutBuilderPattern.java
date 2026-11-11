package com.example.CreationalPattern.BuilderDesignPattern.Problem;

public class WithoutBuilderPattern {
    public static void main(String[] args) {
        House house = new House("Concrete", "Wood", "Shingles", true, false);
        System.out.println(house);
    }
    //Now if I want a constructor with 3 params or 4 parmas then I need to create too many constructor.
    //Also the constructors are overloading.
    
}
