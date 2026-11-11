package com.example.StructuralDesignPattern.DecoratorPattern.Problem;

public class PizzaApp {
    public static void main(String[] args) {
        Pizza pizza = new CheeseOlivePizza();
        System.out.println(pizza.getDescription());
        System.out.println(pizza.getCost());
        //but this is not scalable as we need all combinations so class outburst.
    }
}
