package com.optional;

import java.util.*;

public class UseOptional {
    public static void main(String[] args) {
        Optional<String> name = Optional.of("Rumia");
        System.out.println(name);
        System.out.println(name.get());

        System.out.println(name.isPresent());

        Optional<String> empty = Optional.empty();
        System.out.println(empty.isPresent());

        String city = null;
        Optional<String> cityOptional = Optional.ofNullable(city);
        // System.out.println(cityOptional.get());

        System.out.println("City: " + cityOptional.orElse("City Unknown"));
    }
}
