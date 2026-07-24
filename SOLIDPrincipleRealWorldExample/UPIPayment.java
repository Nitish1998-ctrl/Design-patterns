package com.example.SOLIDPrincipleRealWorldExample;

public class UPIPayment implements Payment {

    //LSP principle
    @Override
    public void pay(double amount){

        System.out.println("Paid "
                + amount
                +" using UPI");

    }

    //We can replace CreditCardPayment with UpiPayment without changing client code.
}
