package com.comparable;

import java.util.*;

public class TestStudent {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();

        list.add(new Student(1, "Alice", 16));
        list.add(new Student(2, "Bob", 15));
        list.add(new Student(3, "Charlie", 17));

        Collections.sort(list);

        for(Student s: list) {
            System.out.println(s);
        }

    }
}
