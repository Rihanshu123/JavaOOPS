package com.example.StructuralDesignPattern.FacadePattern.Solution;

public class APIGateway {
    UserService userService;
    OrderService orderService;
    PaymentService paymentService;
    public APIGateway() {
        this.userService = new UserService();
        this.paymentService = new PaymentService();
        this.orderService = new OrderService();
    }

    //Task
    public String getFullOrderDetails(String userId, String orderId, String paymentId){
        String userDetails = userService.getUserDetails(userId);
        String orderDetails = orderService.getOrderDetails(orderId);
        String paymentProcessing = paymentService.ProcessPayment(paymentId);

        return userDetails + "\n" + orderDetails + "\n" + paymentProcessing; 
    }
}
