package com.example.solidPrinciples.SingleResponsibility.openclosed;

public class EmailNotification implements Notification {

    @Override
    public void send(User user) {


        System.out.println("----------------------------");
        System.out.println("EMAIL NOTIFICATION");
        System.out.println("----------------------------");
        System.out.println("To      : " + user.getEmail());
        System.out.println("Hello " + user.getName());
        System.out.println("Welcome to our application.");
        System.out.println("Email Sent Successfully.");
        System.out.println();
    }
}
