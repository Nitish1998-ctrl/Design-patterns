package com.example.designPatterns.gateway.AbstractFactotyPattern;

public class TwilioEmailService implements EmailService{

    @Override
    public void sendEmail(String message) {

        System.out.println("Twilio Email : " + message);
    }
}
