package com.example.solidPrinciples.SingleResponsibility.openclosed;

public class NotificationService {

    public void notifyUser(Notification notification,
                           User user) {

        notification.send(user);
    }
}
