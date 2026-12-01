package com.cts;

import java.util.*;

public class TestQueue {
    public static void main (String[] args) {
        Queue<Integer> q = new LinkedList<>(); // Woah

        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);

        System.out.println("Front element of the queue: " + q.peek()); 
        System.out.println(q);
        System.out.println("Removes the element: " + q.poll());
        System.out.println(q);

        System.out.println("Front element: " + q.element());
        System.out.println(q);

        
        System.out.println("Remove : " + q.remove());
        System.out.println(q);

        
        System.out.println("Remove : " + q.remove());
        System.out.println(q);

        
        System.out.println("Remove : " + q.remove());
        System.out.println(q);

        
        System.out.println("Remove : " + q.remove());
        System.out.println(q);
        
        // No such element exception - FIFO
        // System.out.println("Remove : " + q.remove());
        // System.out.println(q);
    }
}
