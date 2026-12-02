package com.casestudy.deadlock;

import com.casestudy.producerconsumer.PrinterBuffer;

public class DeadlockExample {
    public static void main(String[] args) throws InterruptedException {
        PrinterBuffer buffer = new PrinterBuffer(2);

        Thread alice = new Thread(() -> {
            try {
                buffer.addPage(3, "Alice");
                buffer.waitUntilFull();
                System.out.println(
                        "Alice: Printer buffer is full; cannot finish print job.");
                buffer.addPage(4);
            } catch (InterruptedException exception) {
                System.err.println("Alice's print job was interrupted.");
                Thread.currentThread().interrupt();
            }
        });
        Thread bob = new Thread(() -> {
            try {
                buffer.addPage(1, "Bob");
                buffer.waitUntilFull();
                System.out.println(
                        "Bob: Printer buffer is full; cannot finish print job.");
                buffer.addPage(2);
            } catch (InterruptedException exception) {
                System.err.println("Bob's print job was interrupted.");
                Thread.currentThread().interrupt();
            }
        });

        System.out.println("Bob: Started large print job");
        bob.start();
        System.out.println("Alice: Started large print job");
        alice.start();

        Thread.sleep(2000);
        System.out.println("DEADLOCK: Alice's next page cannot fit in the full printer buffer.");
        System.out.println("DEADLOCK: Bob's next page cannot fit in the full printer buffer.");
        System.out.println("Neither print job can finish receiving its file.");
    }
}
