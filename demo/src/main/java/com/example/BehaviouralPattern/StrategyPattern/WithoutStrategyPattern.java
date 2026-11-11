package com.example.BehaviouralPattern.StrategyPattern;
class PaymentService{
    public void ProcessPayment(String paymentMethod){
        if(paymentMethod.equals("CreditCard")){
            System.out.println("Making Payment via credit card");
        }
        else if(paymentMethod.equals("Debit card")){
            System.out.println("Making Payment via Debit card");
        }
        else{
            System.out.println("Unsupported payment method");
        }
    }
}
public class WithoutStrategyPattern {
    public static void main(String[] args) {
        PaymentService paymentService = new PaymentService();
        paymentService.ProcessPayment("Debit card");
    }
   //This works but it violates LSP principle as for each new payment we will need to make changes in payment service class.
}
