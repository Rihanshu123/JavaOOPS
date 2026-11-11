package com.example.StructuralDesignPattern.AdapterPattern;


public class EmailNotificationService implements NotificationService{
    public void send(String to, String subject, String body){
        System.out.println("Sending email to" + to);
        System.out.println("Subject" + subject);
    }
}
