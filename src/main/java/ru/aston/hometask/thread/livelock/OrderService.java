package ru.aston.hometask.thread.livelock;

import java.util.concurrent.locks.ReentrantLock;

class OrderService {
    private final String name = "OrderService";
    final ReentrantLock lock = new ReentrantLock();

    public void confirmOrder(PaymentService payment) {
        while (true) {
            if (lock.tryLock()) {
                try {
                    System.out.println(name + ": захватил свой lock, пробую payment");
                    if (payment.lock.tryLock()) {
                        try {
                            System.out.println(name + ": захватил оба lock — работаю");
                            payment.confirmPaymentBack(this);
                            return; // успех
                        } finally {
                            payment.lock.unlock();
                        }
                    } else {
                        System.out.println(name + ": payment занят, отпускаю свой и уступаю");
                    }
                } finally {
                    lock.unlock();
                }
            }
        }
    }

    public void confirmOrderBack(PaymentService payment) {
        System.out.println(name + ": callback from " + payment.getName());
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