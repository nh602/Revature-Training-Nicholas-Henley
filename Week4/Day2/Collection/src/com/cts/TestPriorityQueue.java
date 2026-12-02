package com.cts;

import java.util.*;

public class TestPriorityQueue {
    public static void main(String[] args ) {
        Queue<Integer> queue = new PriorityQueue<>();

        queue.add(10);
        queue.add(20);
        queue.add(30);

        System.out.println(queue);
        System.out.println("Remove first: " + queue.poll());
        System.out.println(queue);
    }
}
