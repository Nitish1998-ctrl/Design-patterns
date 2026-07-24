package com.example.SOLIDPrincipleRealWorldExample;

public class OrderRepository {

    // SRP only responsible for database

    public void save(Order order) {

        System.out.println("Order saved into Database : "
                + order.getOrderId());
    }
}
