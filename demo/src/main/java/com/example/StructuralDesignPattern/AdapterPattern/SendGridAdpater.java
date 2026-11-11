package com.example.StructuralDesignPattern.AdapterPattern;

public class SendGridAdpater implements NotificationService{
    private SendGridService sendGridService;
    public SendGridAdpater(SendGridService sendGridService){
        this.sendGridService= sendGridService;
    }
    @Override 
    public void send(String to, String subject, String body){
        //Adapter method -> converts parmaters and calls to send grid method
        sendGridService.sendEmail(to, subject, body);
    }
}
 