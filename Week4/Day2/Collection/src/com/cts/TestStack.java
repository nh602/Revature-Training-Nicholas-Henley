package com.cts;

import java.util.*;

public class TestStack {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();

        stack.push(1);
        stack.push(2);
        stack.push(3);


        System.out.println(stack);

        System.out.println("Top: " + stack.pop());
        System.out.println(stack);

        System.out.println("Top: " + stack.pop());
        System.out.println(stack);

        System.out.println("Top: " + stack.pop());
        System.out.println(stack);

        // Empty Stack Exception
        // System.out.println("Top: " + stack.pop());
        // System.out.println(stack);
    }
}
