package com.multithreading.runnable;

public class UseRunnable {
    public static void main(String[] args) {
        Thread t1 = new Thread(new MyRunnable(), "Task 1");
        Thread t2 = new Thread(new MyRunnable(), "Task 2");

        t1.start();
        try {
            t1.join();      // Waits for t1 to finish
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        t2.start();
    }
    
}
