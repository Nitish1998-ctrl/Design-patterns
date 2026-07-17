package com.example.designPatterns.gateway.Singelton;

public class DatabaseConnection {

    // 1. Private static variable (volatile ensures visibility across threads)
    private static volatile DatabaseConnection instance;


    // 2. Private constructor to block external instantiation
    private DatabaseConnection() {

        // Prevent reflection API from breaking the singleton
        if (instance != null) {

            throw new RuntimeException("DatabaseConnection instance has not been created");
        }

        System.out.println("DatabaseConnection Initialized");
    }

    // 3. Public static method to provide global access
    public static DatabaseConnection getInstance() {

        // First check (no locking for performance)
        if (instance == null) {
            // Thread safety lock
            synchronized (DatabaseConnection.class) {
                // Second check (inside the lock)
                if (instance == null) {

                    instance = new DatabaseConnection();
                }
            }
        }
        return instance;
    }

    public static void main(String[] args) {
        DatabaseConnection connection1 = DatabaseConnection.getInstance();
        DatabaseConnection connection2 = DatabaseConnection.getInstance();

        // Verify both references point to the exact same memory object
        System.out.println(connection1 == connection2);
    }
}
