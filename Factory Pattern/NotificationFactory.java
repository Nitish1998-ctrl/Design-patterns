package com.example.designPatterns.gateway.Factory;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class NotificationFactory {


    private static final Map<String, Supplier<Notification>> notificationMap = new HashMap<>();


     static{

        notificationMap.put("EMAIL", EmailNotification::new);
        notificationMap.put("SMS", SMSNotification::new);
        notificationMap.put("PUSH", PushNotification::new);

    };


     //Better Factory Using a Map (Production Style)
    public static Notification getNotification(String type){

        Supplier<Notification> supplier = notificationMap.get(type.toUpperCase());

        if(supplier == null){

            throw new IllegalArgumentException(String.format("Notification type %s not found", type));
        }

        return supplier.get();
    }


    // Normal code flow only for Dev and Testing environment
    public static Notification getNotification2(String type) {

        if (type == null) {
            throw new IllegalArgumentException("Notification type cannot be null");
        }

        switch (type.toUpperCase()) {

            case "EMAIL":
                return new EmailNotification();

            case "SMS":
                return new SMSNotification();

            case "PUSH":
                return new PushNotification();

            default:
                throw new IllegalArgumentException("Invalid Notification Type");

        }

    }
}
