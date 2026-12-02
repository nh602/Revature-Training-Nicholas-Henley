package com.stream;

import java.util.*;
import java.util.stream.Collectors;

public class UseStream {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();

        list.add("Martha Stewart");
        list.add("Martha Stewart");
        list.add("Bob Marley");
        list.add("Captain Jack Sparrow");
        list.add("Donald Drumpf");
        list.add("Danny Boi");
        list.add("Danny Boi");

        list.stream()
            .filter(s -> s.startsWith("D"))
            .map(String::toUpperCase)
            .forEach(System.out::println);

        List<String> res = list.stream()
                               .sorted()
                               .map(String::toUpperCase)
                               .collect(Collectors.toList());

        System.out.println(res);

        boolean matchToResult = list.stream().anyMatch(s -> s.startsWith("D"));
        System.out.println(matchToResult);

        long total = list.stream().filter(s -> s.startsWith("D")).count();
        System.out.println(total);

        list.stream().skip(3).limit(2).forEach(System.out::println);
        
    }
}
