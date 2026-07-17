package com.example.designPatterns.gateway.AbstractFactotyPattern;

public class AwsSmsService implements SmsService{


    @Override
    public void sendSms(String message) {
        System.out.println("AWS SMS : " + message);
    }
}
