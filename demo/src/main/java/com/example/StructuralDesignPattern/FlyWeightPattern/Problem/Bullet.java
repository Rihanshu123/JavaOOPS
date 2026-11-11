package com.example.StructuralDesignPattern.FlyWeightPattern.Problem;

public class Bullet {
    private String color; //Intrinsic
    private int x,y; //Extrinsic
    private int velocity;
    public Bullet(String color, int x, int y, int velocity){
        this.color = color;
        this.x = x;
        this.y = y;
        this.velocity = velocity;
        System.out.println("Creating bullet at +" + x + y);
    }

    public void display(){
        System.out.println("Bullet at " +  x + y + "moving at" + velocity);
    }
}
