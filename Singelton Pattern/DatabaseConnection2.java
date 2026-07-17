package com.example.designPatterns.gateway.Singelton;

public enum DatabaseConnection2 {

    INSTANCE;

    DatabaseConnection2() {
        System.out.println("Database Connection Initialized");
    }

    public void connect() {

        System.out.println("Connected to Database");

    }

    public void disconnect() {

        System.out.println("Disconnected");

    }
}
