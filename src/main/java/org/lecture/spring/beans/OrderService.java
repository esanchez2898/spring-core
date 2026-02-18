package org.lecture.spring.beans;

public class OrderService {

    private final PaymentService paymentService;
    private final NotificationService notificationService;

    // Constructor para Inyección de Dependencias
    public OrderService(PaymentService paymentService, NotificationService notificationService) {
        this.paymentService = paymentService;
        this.notificationService = notificationService;
    }

    public void processOrder(String item, double price) {
        System.out.println("Processing order for: " + item);
        boolean success = paymentService.processPayment(price);
        if (success) {
            notificationService.sendNotification("Order confirmed for " + item + " - $" + price);
        }
    }
}