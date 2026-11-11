package com.example.BehaviouralPattern.StrategyPattern;

interface PaymentStrategy{
    void ProcessPayment();
}
class PaymentServiceWithStrategy{
    private PaymentStrategy strategy;
    public void SetPaymentStrategy(PaymentStrategy strategy){
        this.strategy  = strategy;
    }
    public void Pay(){
        strategy.ProcessPayment(); //Polymorphic behaviour/
    }
}
//Concrete strategy
class CreditCardPayment implements PaymentStrategy{

    @Override
    public void ProcessPayment() {
        // TODO Auto-generated method stub
        System.out.println("Making payment via Credit card");
    }

} 

class DebitCardPayment implements PaymentStrategy{

    @Override
    public void ProcessPayment() {
        // TODO Auto-generated method stub
        System.out.println("Making payment via Debit card");
    }

}
public class StrategyPattern {
    public static void main(String[] args) {
        PaymentServiceWithStrategy service = new PaymentServiceWithStrategy();
        service.SetPaymentStrategy(new CreditCardPayment());
        service.Pay();
        //Now if I want to introduce UPI payment, I will just create a new UPIPayment class that
        //implements PaymentServiceWithStrategy and call it without changing any exisitng code.
    }
}
