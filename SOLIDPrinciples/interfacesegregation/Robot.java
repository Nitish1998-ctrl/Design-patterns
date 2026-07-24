package com.example.solidPrinciples.SingleResponsibility.interfacesegregation;

public class Robot implements Workable {
    @Override
    public void work() {

        System.out.println("--------------------------------");
        System.out.println("Robot is Working...");
        System.out.println("Assembling Car Parts.");
    }
}
