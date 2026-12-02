package com.synchronization;

public class BankAccount {
    private int balance = 10000;

    public synchronized void deposit (int amount) {
        System.out.println(Thread.currentThread().getName() + " is depositing: " + amount);
        int newBalance = balance + amount;
        
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e ){
            e.printStackTrace();
        }

        balance = newBalance;
        System.out.println("Balance is equal to: " + balance);
    }

    public synchronized void withdraw(int amount) {
        System.out.println(Thread.currentThread().getName() + " is withdrawing: " + amount);
        int newBalance = balance - amount;

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        balance = newBalance;
        System.out.println("Balance is equal to: " + balance);
    }

    public synchronized void checkBalance() {
        System.out.println(Thread.currentThread().getName() + " is checking balance.");
        System.out.println("Balance is equal to: " + balance);
    }
}
