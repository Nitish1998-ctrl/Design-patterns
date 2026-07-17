package com.example.designPatterns.gateway.AbstractFactotyPattern;

public class AbstractFactoryMain {

    public static void main(String[] args) {

        NotificationFactory factory =
                new AwsNotificationFactory();

        NotificationClient client =
                new NotificationClient(factory);

        client.sendNotification();

    }
}
