package com.example.StructuralDesignPattern.FacadePattern.Problem;

public class Client {
    public static void main(String[] args) {
        UserService userService =  new UserService();
        OrderService orderService = new OrderService();
        PaymentService paymentService = new PaymentService();
        System.out.println(userService.getUserDetails("Ram"));
        System.out.println(orderService.getOrderDetails("Order124"));
        //Not good
    }
}
