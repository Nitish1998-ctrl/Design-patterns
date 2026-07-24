package com.example.solidPrinciples.SingleResponsibility.singleresponsibility;

public class UserService {

    public void save(User user) {


        System.out.println("--------------------------------");
        System.out.println("Saving User into Database...");
        System.out.println("User Id   : " + user.getId());
        System.out.println("User Name : " + user.getName());
        System.out.println("Email     : " + user.getEmail());
        System.out.println("User Saved Successfully.");
        System.out.println("--------------------------------");
    }
}
