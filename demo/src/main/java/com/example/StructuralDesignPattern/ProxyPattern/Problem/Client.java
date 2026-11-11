package com.example.StructuralDesignPattern.ProxyPattern.Problem;

public class Client {
    public static void main(String[] args) {
        Image img1 = new RealImage("doc.png");
        Image img2 = new RealImage("doc.png");
        //We are loading twice although it is not needed.
    }
}
