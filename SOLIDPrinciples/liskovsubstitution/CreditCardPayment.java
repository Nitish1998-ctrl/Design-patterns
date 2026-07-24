package com.example.solidPrinciples.SingleResponsibility.liskovsubstitution;

public class CreditCardPayment implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Paid using Credit Card : " + amount);
    }
}
