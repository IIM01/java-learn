package ru.aston.hometask.thread.livelock;

public class Main {
    public static void main(String[] args) {
        final OrderService order = new OrderService();
        final PaymentService payment = new PaymentService();

        new Thread(() -> order.confirmOrder(payment)).start();
        new Thread(() -> payment.confirmPayment(order)).start();
    }
}
