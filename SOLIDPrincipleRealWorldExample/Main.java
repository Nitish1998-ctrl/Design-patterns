package com.example.SOLIDPrincipleRealWorldExample;

public class Main {

    public static void main(String[] args) {

        User user =
                new User(
                        1L,
                        "Nitish",
                        "nitish@gmail.com");

        Order order =
                new Order(
                        1001L,
                        5000);

        Payment payment =
                new UPIPayment();

        Notification notification =
                new EmailNotification();

        OrderRepository repository =
                new OrderRepository();

        OrderService service =
                new OrderService(
                        payment,
                        notification,
                        repository);

        service.placeOrder(user,order);

        System.out.println();

        HumanEmployee human =
                new HumanEmployee();

        human.work();
        human.eat();
        human.sleep();

        System.out.println();

        RobotEmployee robot =
                new RobotEmployee();

        robot.work();

    }
}
