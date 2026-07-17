package com.example.designPatterns.gateway.AbstractFactotyPattern;

public class TwilioNotificationFactory implements NotificationFactory {

    @Override
    public EmailService createEmailService() {

        return new TwilioEmailService();

    }

    @Override
    public SmsService createSmsService() {

        return new TwilioSmsService();

    }
}
