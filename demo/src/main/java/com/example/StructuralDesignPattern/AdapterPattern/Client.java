package com.example.StructuralDesignPattern.AdapterPattern;

import javax.management.Notification;

public class Client {
    public static void main(String[] args) {
        NotificationService emailService = new EmailNotificationService();
        emailService.send("me", "Hi", "Wassup");

        NotificationService emailServiceUsingSendGRid = new SendGridAdpater(new SendGridService());
        emailServiceUsingSendGRid.send("me", "Hi", "Wassup");
    }
}
