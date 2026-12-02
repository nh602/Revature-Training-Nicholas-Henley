package com.cts;

import java.util.*;

public class TestTreeSet {
    public static void main(String[] args) {
        TreeSet<Integer> tree = new TreeSet<>();

        tree.add(40);
        tree.add(10);
        tree.add(30);
        tree.add(20);

        System.out.println(tree);

        TreeSet<String> tree2 = new TreeSet<>();
        tree2.add("Bob");
        tree2.add("Doug");
        tree2.add("Charlie");
        tree2.add("Alice");

        System.out.println(tree2);
    }
}
