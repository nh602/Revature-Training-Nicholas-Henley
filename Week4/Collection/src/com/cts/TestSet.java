package com.cts;

import java.util.*;

public class TestSet {
    public static void main(String[] args) {
        Set<String> set = new HashSet<>();

        set.add("Apple");
        set.add("Banana");
        set.add("Orange");
        set.add("Banana"); // A Set does not store duplicate elements.

        System.out.println("Set: " + set);
        System.out.println("Contains Apple: " + set.contains("Apple"));

        set.remove("Orange");
        System.out.println("\nAfter removing Orange:");
        for (String fruit : set) {
            System.out.println(fruit);
        }

        System.out.println("Size: " + set.size());
    }
}
