package com.cts;

import java.util.*;

public class TestArrayList {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        
        for (int i = 1; i <= 10; i++){
            list.add("Item " + i);
        }
        list.add("Item " + 2);

        System.out.println(list);

        // Print All Elements
        // for (int i = 0; i < list.size(); i++){
        //     System.out.println(list.get(i));
        // }

        // For each loop
        System.out.println("\nFor Each");
        for(String item: list) {
            System.out.println(item);
        }

        // Iterator
        System.out.println("\nIterator");
        Iterator<String> iter = list.iterator();
        while (iter.hasNext()){
            System.out.println(iter.next());
        }

        System.out.println("\nList Iterator Forwards");
        ListIterator<String> liter = list.listIterator();
        while(liter.hasNext()) {
            System.out.println(liter.next());
        }

        System.out.println("\nList Iterator Backwards");
        while(liter.hasPrevious()) {
            System.out.println(liter.previous());
        }

        System.out.println("\nSize: " + list.size());
        System.out.println(list.contains("Item 6"));
        System.out.println(list.indexOf("Item 2"));
        System.out.println(list.lastIndexOf("Item 2"));

        // List of type object
        List items = new ArrayList();
        items.add("Item 1");
        items.add(5);                               // Auto cast to Integer object


        System.out.println("\nGeneric Object Loop");
        for (Object item: items) {
            System.out.println(item);
            if (item.getClass() == String.class) {
                System.out.println("Length of str <%s>: ".formatted(item) + ((String) item).length());
            }

        }
    }
}