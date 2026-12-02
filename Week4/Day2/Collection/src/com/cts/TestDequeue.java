package com.cts;

import java.util.*;

public class TestDequeue {
    public static void main(String[] args){
        Deque<Integer> deque = new ArrayDeque<>();
        deque.addLast(10);
        deque.addLast(20);
        deque.addLast(30);
        deque.addLast(40);

        System.out.println(deque);

        deque.addFirst(5);
        deque.addLast(50);

        System.out.println(deque);


        System.out.println("\nFirst Element: " + deque.peekFirst());
        System.out.println(deque);
        
        System.out.println("Last Element: " + deque.peekLast());
        System.out.println(deque);

        System.out.println("\nRemove first element: " + deque.pollFirst());
        System.out.println("Remove last element: " + deque.pollLast());

        System.out.println(deque);
    }
}
