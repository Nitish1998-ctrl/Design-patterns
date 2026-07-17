package com.example.designPatterns.gateway.AbstractFactotyPattern;

public class NotificationClient {

    private final EmailService emailService;

    private final SmsService smsService;

    public NotificationClient(
            NotificationFactory factory) {

        this.emailService =
                factory.createEmailService();

        this.smsService =
                factory.createSmsService();

    }

    public void sendNotification() {

        emailService.sendEmail(
                "Welcome User");

        smsService.sendSms(
                "OTP : 123456");

    }
}
