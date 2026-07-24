package com.example.solidPrinciples.SingleResponsibility.openclosed;

public class Main {

    public static void main(String[] args) {

        User user = new User(
                101L,
                "Nitish",
                "nitish@gmail.com"
        );

        NotificationService service = new NotificationService();

        // Email Notification

        Notification email = new EmailNotification();
        service.notifyUser(email, user);

        // SMS Notification

        Notification sms = new SmsNotification();
        service.notifyUser(sms, user);
    }
}
