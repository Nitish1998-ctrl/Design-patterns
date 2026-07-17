package com.example.designPatterns.gateway.Singelton;

public class SingletonMain {

    public static void main(String[] args) {

        DatabaseConnection2 connection1 =
                DatabaseConnection2.INSTANCE;

        DatabaseConnection2 connection2 =
                DatabaseConnection2.INSTANCE;

        connection1.connect();

        System.out.println(connection1 == connection2);

    }

//    Database Connection Initialized
//    Connected to Database
//    true
}
