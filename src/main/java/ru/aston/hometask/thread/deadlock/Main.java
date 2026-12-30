package ru.aston.hometask.thread.deadlock;

public class Main {
    public static void main(String[] args) {
        final OrderService order = new OrderService();
        final PaymentService payment = new PaymentService();

        new Thread(() -> order.confirmOrder(payment)).start();     // T1
        new Thread(() -> payment.confirmPayment(order)).start();   // T2
    }
}
