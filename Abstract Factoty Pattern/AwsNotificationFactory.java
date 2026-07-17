package com.example.designPatterns.gateway.AbstractFactotyPattern;

public class AwsNotificationFactory implements NotificationFactory {

    @Override
    public EmailService createEmailService() {

        return new AwsEmailService();
    }

    @Override
    public SmsService createSmsService() {
        return new AwsSmsService();
    }
}
