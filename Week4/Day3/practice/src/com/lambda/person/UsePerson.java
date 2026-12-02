package com.lambda.person;

import java.util.*;

public class UsePerson {
    public static void main(String[] args) {
        List<Person> list = Arrays.asList(
            new Person("Sam", "DSouza", 21),
            new Person( "billy", "bob", 23),
            new Person("Sally", "Mae", 25)
        );

        // for (Person p: list) {
        //     System.out.println(p);
        // }

        list.forEach(p -> System.out.println(p));
    }
}
