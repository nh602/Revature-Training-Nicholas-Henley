package com.synchronization;

public class UseBankAccount {
    public static void main(String[] args) {
        BankAccount ba = new BankAccount();

        Thread t1 = new Thread(() -> {
            ba.withdraw(5000);
        }, "Customer-1");

        Thread t2 = new Thread(() -> {
            ba.deposit(5000);
        }, "Customer-2");

        Thread t3 = new Thread(() -> {
            ba.withdraw(5000);
        }, "Customer-3");

        t3.setPriority(Thread.MAX_PRIORITY);
        t1.setPriority(Thread.MIN_PRIORITY);

        t1.start();
        t2.start();
        t3.start();

        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (Exception e) {
            e.printStackTrace();
        }

        ba.checkBalance();
    }
}
