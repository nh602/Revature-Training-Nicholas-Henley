package com.cts;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class TestArrayUsingAI {
    public static void main(String[] args) {
        List<Float> scores = new ArrayList<>();
        scores.add(87.5f);
        scores.add(92.0f);
        scores.add(78.5f);
        scores.add(95.0f);

        // Use an index with get() when you need each element's position.
        System.out.println("Indexed for loop");
        for (int i = 0; i < scores.size(); i++) {
            System.out.println(scores.get(i));
        }

        // Use enhanced for when you need each element without its index.
        System.out.println("\nEnhanced for loop");
        for (Float score : scores) {
            System.out.println(score);
        }

        // Use an Iterator's hasNext() and next() to move through the list.
        System.out.println("\nIterator");
        Iterator<Float> iterator = scores.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        // Use ListIterator's hasNext() and next() for forward traversal.
        System.out.println("\nListIterator forward");
        ListIterator<Float> listIterator = scores.listIterator();
        while (listIterator.hasNext()) {
            System.out.println(listIterator.next());
        }

        // After moving forward, use hasPrevious() and previous() to go backward.
        System.out.println("\nListIterator backward");
        while (listIterator.hasPrevious()) {
            System.out.println(listIterator.previous());
        }

        // Use forEach() with a Consumer, such as this method reference.
        System.out.println("\nforEach");
        scores.forEach(System.out::println);
    }
}
