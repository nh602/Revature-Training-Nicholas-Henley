package com.comparator;

import java.util.*;

public class TestStudentCompare {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();

        list.add(new Student(1, "Alice", 16));
        list.add(new Student(2, "Bob", 15));
        list.add(new Student(3, "Charlie", 17));

        Collections.sort(list, new AgeComparator());

        Iterator<Student> it = list.iterator();
        while(it.hasNext()) {
            System.out.println(it.next());
        }

        Collections.sort(list, new NameComparator());
        
        it = list.iterator();
        while(it.hasNext()) {
            System.out.println(it.next());
        }
    }    
}
