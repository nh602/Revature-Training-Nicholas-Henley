package com.multithreading.thread;

public class UseThread {
    public static void main(String[] args) {
        Thread t1 = new MyThread();
        Thread t2 = new MyThread();

        t1.start();
         // Wait until the thread enters TIMED_WAITING
        while (t1.getState() != Thread.State.TIMED_WAITING) {
            try{
                Thread.sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("While thread is sleeping: " + t1.getState());

        try {
            t1.join();      // Waits for t1 to finish
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        t2.start();
    }
    
}
