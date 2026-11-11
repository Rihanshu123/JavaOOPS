package com.example.StructuralDesignPattern.FacadePattern.Solution;

public class Client {
    public static void main(String[] args) {
        APIGateway apiGateway = new APIGateway();
        System.out.println(apiGateway.getFullOrderDetails("123", "146" ,"cash"));
    }
}
