package ru.aston.hometask.thread.livelock;

import java.util.concurrent.locks.ReentrantLock;

class PaymentService {
    private final String name = "PaymentService";
    final ReentrantLock lock = new ReentrantLock();

    public void confirmPayment(OrderService order) {
        while (true) {
            if (lock.tryLock()) {
                try {
                    System.out.println(name + ": захватил свой lock, пробую order");
                    if (order.lock.tryLock()) {
                        try {
                            System.out.println(name + ": захватил оба lock — работаю");
                            order.confirmOrderBack(this);
                            return;
                        } finally {
                            order.lock.unlock();
                        }
                    } else {
                        System.out.println(name + ": order занят, отпускаю свой и уступаю");
                    }
                } finally {
                    lock.unlock();
                }
            }
        }
    }

    public void confirmPaymentBack(OrderService order) {
        System.out.println(name + ": callback from " + order.getName());
    }

    public String getName() {
        return name;
    }

    private static void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
