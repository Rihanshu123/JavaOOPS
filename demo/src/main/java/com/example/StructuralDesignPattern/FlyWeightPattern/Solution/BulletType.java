package com.example.StructuralDesignPattern.FlyWeightPattern.Solution;
//FlyWeight class
public class BulletType {
    private String color; //Intrinsic

    public BulletType(String color) {
        this.color = color;
        System.out.println("Creating bullet type with color" + color);
    }
}
