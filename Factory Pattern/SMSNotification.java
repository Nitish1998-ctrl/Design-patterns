package com.example.designPatterns.gateway.Factory;

public class SMSNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("SMS Sent : " + message);
    }
}
