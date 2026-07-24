package com.example.solidPrinciples.SingleResponsibility.liskovsubstitution;

public class UpiPayment implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Paid using UPI : " + amount);
    }
}
