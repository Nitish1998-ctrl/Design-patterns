package com.example.designPatterns.gateway.AbstractFactotyPattern;

public class AwsEmailService implements EmailService {


    @Override
    public void sendEmail(String message) {
        System.out.println("AWS Email : " + message);
    }
}
