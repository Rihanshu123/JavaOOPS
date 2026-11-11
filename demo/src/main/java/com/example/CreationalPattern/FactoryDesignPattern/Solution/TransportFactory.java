package com.example.CreationalPattern.FactoryDesignPattern.Solution;

public class TransportFactory {
    public static Transport createTransport(String type){
        switch(type.toLowerCase()){
            case "car":
                return new Car();
            case "bike":
                return new Bike();
            case "bus":
                return new BUs();
            default:
                throw new IllegalArgumentException("Unsupported transport type");
        }
    }
}
