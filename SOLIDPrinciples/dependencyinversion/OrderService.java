package com.example.solidPrinciples.SingleResponsibility.dependencyinversion;

public class OrderService {

    private Notification notification;

    public OrderService(Notification notification) {

        this.notification = notification;
    }

    public void placeOrder(User user) {

        System.out.println("Order placed.");

        notification.send(user);
    }
}
