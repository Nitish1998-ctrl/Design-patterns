package com.example.solidPrinciples.SingleResponsibility.singleresponsibility;

public class NotificationService {

    public void sendEmail(User user) {

        System.out.println("--------------------------------");
        System.out.println("Sending Welcome Email...");
        System.out.println("To      : " + user.getEmail());
        System.out.println("Hello " + user.getName() + ",");
        System.out.println("Welcome to our application.");
        System.out.println("Email Sent Successfully.");
        System.out.println("--------------------------------");
    }
}
