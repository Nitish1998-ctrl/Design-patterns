package com.example.solidPrinciples.SingleResponsibility.openclosed;

public class SmsNotification implements Notification {


    @Override
    public void send(User user) {

        System.out.println("----------------------------");
        System.out.println("SMS NOTIFICATION");
        System.out.println("----------------------------");
        System.out.println("Sending SMS to : " + user.getName());
        System.out.println("SMS Sent Successfully.");
        System.out.println();
    }
}
