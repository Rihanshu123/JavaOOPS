package com.example.CreationalPattern.FactoryDesignPattern.Problem;

public class TransportService {
    public static void main(String[] args) {
        Transport car = new Car();
        Transport bike = new Bike();
        //now if we want bus so client will have to create a bus object
        //so our client Transport Service is tightly coupled with concrete objects like Bike Car etc
    }
}
