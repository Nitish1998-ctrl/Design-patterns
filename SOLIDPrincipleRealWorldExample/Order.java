package com.example.SOLIDPrincipleRealWorldExample;

import lombok.Data;

@Data
public class Order {

    private Long orderId;
    private double amount;

    public Order(Long orderId,double amount){
        this.orderId=orderId;
        this.amount=amount;
    }
}
