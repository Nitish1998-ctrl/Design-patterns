package com.example.solidPrinciples.SingleResponsibility.singleresponsibility;

public class Main {

    public static void main(String[] args) {

        User user = new User(
                101L,
                "Nitish",
                "nitish@gmail.com"
        );

        // Step 2 : Save User

        UserService userService = new UserService();
        userService.save(user);

        // Step 3 : Send Email

        NotificationService notificationService = new NotificationService();
        notificationService.sendEmail(user);
    }
}
