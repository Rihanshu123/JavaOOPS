package com.example.StructuralDesignPattern.FlyWeightPattern.Solution;

public class Bullet {
    private BulletType type;
    private int x,y; //Extrinsic
    private int velocity;
    public Bullet(String color, int x, int y, int velocity){
        this.x = x;
        this.y = y;
        this.velocity = velocity;
        this.type = BulletTypeFactory.getBulletType(color);
        System.out.println("Creating bullet at" + "(" + x + ")" + "(" + y + ")");
    }

    public void display(){
        System.out.println("Bullet at " +  x + y + "moving at" + velocity);
    }
}
