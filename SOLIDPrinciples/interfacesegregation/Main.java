package com.example.solidPrinciples.SingleResponsibility.interfacesegregation;

public class Main {

    public static void main(String[] args) {


        System.out.println("===== HUMAN =====");

        Human human = new Human();

        human.work();
        human.eat();
        human.sleep();

        System.out.println();

        System.out.println("===== ROBOT =====");

        Robot robot = new Robot();

        robot.work();
    }
}
