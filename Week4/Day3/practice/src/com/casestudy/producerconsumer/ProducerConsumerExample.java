package com.casestudy.producerconsumer;

public class ProducerConsumerExample {
    static final int NUMBER_OF_PAGES = 10;

    public static void main(String[] args) throws InterruptedException {
        PrinterBuffer buffer = new PrinterBuffer(1);

        Thread producer = new Thread(() -> {
            for (int page = 1; page <= NUMBER_OF_PAGES; page++) {
                try {
                    buffer.addPage(page);
                } catch (InterruptedException exception) {
                    System.err.println("The producer was interrupted.");
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        });
        Thread consumer = new Thread(() -> {
            for (int page = 1; page <= NUMBER_OF_PAGES; page++) {
                try {
                    buffer.printPage();
                } catch (InterruptedException exception) {
                    System.err.println("The consumer was interrupted.");
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        });

        producer.start();
        consumer.start();

        producer.join();
        consumer.join();
        System.out.println("All pages have been printed.");
    }
}
