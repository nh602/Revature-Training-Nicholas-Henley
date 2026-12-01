package com.cts;

import java.util.*;

public class TestLinkedList {
    public static void main(String[] args) {
        List<String> list = new LinkedList<>();
        list.add("Item 1");
        list.add("Item 1");
        list.add("Item 3");
        list.add("Item 4");
        list.add("Item 5");
        list.add("Item 6");
        list.add("Item 7");


        System.out.println(list.get(2));

        for(String item: list) {
            System.out.println(item);
        }
    }
}
