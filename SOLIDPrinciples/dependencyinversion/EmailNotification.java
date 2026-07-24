package com.example.solidPrinciples.SingleResponsibility.dependencyinversion;

import com.example.solidPrinciples.SingleResponsibility.openclosed.Notification;
import com.example.solidPrinciples.SingleResponsibility.openclosed.User;

public class EmailNotification implements Notification {

    @Override
    public void send(User user) {
        System.out.println("Email sent.");
    }
}
