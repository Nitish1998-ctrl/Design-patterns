package com.example.designPatterns.gateway.AbstractFactotyPattern;

public class TwilioSmsService implements SmsService{

    @Override
    public void sendSms(String message) {

        System.out.println("Twilio SMS : " + message);
    }
}
