package com.example.SOLIDPrincipleRealWorldExample;

public class EmailNotification implements Notification {

    @Override
    public void send(User user){

        System.out.println("Email sent to "
                + user.getEmail());

    }
}
