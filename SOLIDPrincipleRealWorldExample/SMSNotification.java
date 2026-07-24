package com.example.SOLIDPrincipleRealWorldExample;

public class SMSNotification implements Notification {


    //OCP
    @Override
    public void send(User user) {

        System.out.println("SMS sent to "
                + user.getName());

        //Tomorrow we can create WhatsappNotification without modifying existing code.

    }
}
