package com.example.solidPrinciples.SingleResponsibility.interfacesegregation;

public class Human implements Sleepable, Eatable, Workable
{
    @Override
    public void work() {

        System.out.println("--------------------------------");
        System.out.println("Human is Working...");
        System.out.println("Writing Java Code.");
    }

    @Override
    public void eat() {

        System.out.println("--------------------------------");
        System.out.println("Human is Eating...");
        System.out.println("Having Lunch.");
    }

    @Override
    public void sleep() {

        System.out.println("--------------------------------");
        System.out.println("Human is Sleeping...");
        System.out.println("Sleeping for 8 hours.");
    }
}
