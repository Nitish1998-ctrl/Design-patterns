package com.example.designPatterns.gateway.Factory;

public class FactoryMain {

    public static void main(String[] args) {

        Notification notification =
                NotificationFactory.getNotification("EMAIL");

        notification.send("Transaction Successful");

    }
}
