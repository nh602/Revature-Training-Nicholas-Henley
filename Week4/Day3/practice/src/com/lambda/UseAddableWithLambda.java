package com.lambda;

import java.util.ArrayList;

public class UseAddableWithLambda {
    public static void main(String[] args) {
        Addable ad1 = (a,b) -> (a+b);
        System.out.println(ad1.add(1, 2));

        Addable ad2 = (int a, int b) -> { return (a+b);};
        System.out.println(ad2.add(2, 17));

        ArrayList<String> list = new ArrayList<>();
        list.add("1");
        list.add("2");
        list.add("I like coffee");

        list.forEach((s) -> System.out.println(s));
    }
}
