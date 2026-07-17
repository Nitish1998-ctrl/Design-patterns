package com.example.designPatterns.gateway.Factory;

public class EmailNotification implements Notification {

    @Override
    public void send(String message) {
        System.out.println("Email Sent : " + message);
    }
}
