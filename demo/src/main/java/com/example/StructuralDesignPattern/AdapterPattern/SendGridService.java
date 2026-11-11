package com.example.StructuralDesignPattern.AdapterPattern;

public class SendGridService {
    public void sendEmail(String recipient, String title, String content){
        System.out.println("Sending email via recepient" + recipient);
        System.out.println("Title" + title);
        System.out.println("Body" + content);
    }
}
