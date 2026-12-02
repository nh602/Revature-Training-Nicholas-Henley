package com.casestudy.producerconsumer;

import java.util.ArrayList;

public class PrinterBuffer {
    private final ArrayList<Integer> pages = new ArrayList<Integer>();
    private final int capacity;

    public PrinterBuffer(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Buffer capacity must be positive.");
        }

        this.capacity = capacity;
    }

    // Add page (just page number)
    public synchronized void addPage(int newPage) throws InterruptedException {
        addPageWhenSpaceIsAvailable(newPage);
        System.out.println("\u001B[31mProducer\u001B[0m produced: page "
                + newPage + " on the print buffer");
        notifyAll();
    }

    // Add page (page number + person name)
    public synchronized void addPage(int newPage, String person)
            throws InterruptedException {
        addPageWhenSpaceIsAvailable(newPage);
        System.out.println(person + ": Added page " + newPage
                + " to the printer buffer.");
        notifyAll();
    }

    // Waits for available space 
    private void addPageWhenSpaceIsAvailable(int newPage)
            throws InterruptedException {
        while (pages.size() == capacity) {
            wait();
        }

        pages.add(newPage);
    }

    public synchronized void printPage() throws InterruptedException {
        while (pages.isEmpty()) {
            wait();
        }

        int printedPage = pages.remove(0);
        System.out.println("\u001B[32mConsumer\u001B[0m consumed: page "
                + printedPage + " on the print buffer");
        notifyAll();
    }

    public synchronized void waitUntilFull() throws InterruptedException {
        while (pages.size() < capacity) {
            wait();
        }
    }
}
