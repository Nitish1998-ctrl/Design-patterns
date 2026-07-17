package com.example.designPatterns.gateway.Factory;

public class PushNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("Push Sent : " + message);
    }
}
