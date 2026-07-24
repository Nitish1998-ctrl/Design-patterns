package com.example.SOLIDPrincipleRealWorldExample;

public class OrderService {

    //This is where DIP comes.
    //
    //Notice we don't create
    //
    //new EmailNotification()
    //
    //new CreditCardPayment()
    //
    //inside.
    //
    //We depend on interfaces.


    private Payment payment;

    private Notification notification;

    private OrderRepository repository;

    public OrderService(Payment payment,
                        Notification notification,
                        OrderRepository repository){

        this.payment=payment;
        this.notification=notification;
        this.repository=repository;

    }

    public void placeOrder(User user,
                           Order order){

        repository.save(order);

        payment.pay(order.getAmount());

        notification.send(user);

        System.out.println("Order Completed.");

    }
}
