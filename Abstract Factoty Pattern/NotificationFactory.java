package com.example.designPatterns.gateway.AbstractFactotyPattern;

public interface NotificationFactory {

    EmailService createEmailService();

    SmsService createSmsService();
}
