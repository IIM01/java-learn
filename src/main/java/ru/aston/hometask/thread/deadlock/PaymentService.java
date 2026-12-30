package ru.aston.hometask.thread.deadlock;

class PaymentService {
    private final String name = "PaymentService";

    public synchronized void confirmPayment(OrderService order) {
        System.out.println(name + ": calling " + order.getName());
        order.confirmOrderBack(this);
    }

    public synchronized void confirmPaymentBack(OrderService order) {
        System.out.println(name + ": callback from " + order.getName());
    }

    public String getName() {
        return name;
    }
}
