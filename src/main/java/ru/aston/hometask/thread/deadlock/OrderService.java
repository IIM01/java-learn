package ru.aston.hometask.thread.deadlock;

class OrderService {
    private final String name = "OrderService";

    public synchronized void confirmOrder(PaymentService payment) {
        System.out.println(name + ": calling " + payment.getName());
        payment.confirmPayment(this);
    }

    public synchronized void confirmOrderBack(PaymentService payment) {
        System.out.println(name + ": callback from " + payment.getName());
    }

    public String getName() {
        return name;
    }
}