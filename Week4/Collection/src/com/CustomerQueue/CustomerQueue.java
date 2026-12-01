package com.CustomerQueue;

import java.util.ArrayDeque;
import java.util.Queue;

public class CustomerQueue {
    public static void main(String[] args) {
        Queue<Customer> requests = new ArrayDeque<>();
        requests.add(new Customer(1, "Alice Smith", "101 Main Street", 1001));
        requests.add(new Customer(2, "Bob Jones", "202 Oak Avenue", 1002));
        requests.add(new Customer(3, "Carol Lee", "303 Pine Road", 1003));
        requests.add(new Customer(4, "David Kim", "404 Maple Drive", 1004));
        requests.add(new Customer(5, "Eva Patel", "505 Cedar Lane", 1005));

        int processedRequests = 0;
        while (!requests.isEmpty()) {
            Customer customer = requests.remove();
            System.out.println("Processing request: " + customer);
            processedRequests++;
        }

        System.out.println("Customer requests processed: " + processedRequests);
    }
}
