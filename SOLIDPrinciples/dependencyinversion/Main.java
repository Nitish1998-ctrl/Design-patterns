package com.example.solidPrinciples.SingleResponsibility.dependencyinversion;

public class Main {

    public static void main(String[] args) {


        User user =
                new User(1L,
                        "Nitish",
                        "nitish@gmail.com");

        Notification email =
                new EmailNotification();

        OrderService service =
                new OrderService(email);

        service.placeOrder(user);
    }
}
