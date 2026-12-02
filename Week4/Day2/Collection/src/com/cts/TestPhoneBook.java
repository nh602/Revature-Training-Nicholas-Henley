package com.cts;

import java.util.*;

public class TestPhoneBook {
    public static void main(String[] args) {
        // Phone Book
        Map<String, String> pb = new HashMap<>();

        pb.put ("Alice", "111-111-1111");
        pb.put ("Bob", "222-222-2222");
        pb.put ("Carol", "333-333-3333");
        pb.put ("David", "444-444-4444");
        pb.put ("Eve", "555-555-5555");

        System.out.println("Bob's number: " + pb.get("Bob"));

        if(pb.containsKey("Ethan")) {
            System.out.println("Ethan's number: " + pb.get("Ethan"));
        } else {
            System.out.println("Entry doesn't exist.");
        }

        for (String key: pb.keySet()){
            System.out.println(key);
        }

        for (String val: pb.values()) {
            System.out.println(val);
        }

        for(Map.Entry<String, String> entry: pb.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}
