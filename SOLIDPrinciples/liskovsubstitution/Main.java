package com.example.solidPrinciples.SingleResponsibility.liskovsubstitution;

public class Main {

    public static void main(String[] args) {

        Payment payment = new CreditCardPayment();

        payment.pay(1000);

        payment = new UpiPayment();

        payment.pay(500);
    }
}
