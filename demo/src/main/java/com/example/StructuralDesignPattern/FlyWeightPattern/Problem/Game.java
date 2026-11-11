package com.example.StructuralDesignPattern.FlyWeightPattern.Problem;

public class Game {
    //5 bullet objects
    public static void main(String[] args) {
        //5 red bullets
        for(int i=0;i<5;i++){
            Bullet bullet = new Bullet("Red", i*10, i*12, i*2);
        }
        //5 green bullets
        for(int i=0;i<5;i++){
            Bullet bullet = new Bullet("Green", i*10, i*12, i*2);
        }
        //Problems
        //Memory overhead //every bullet stores redundant data
        //Performance : slow when many bullets are created
    }
}
