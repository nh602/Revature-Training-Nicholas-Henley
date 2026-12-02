package com.fp;

@FunctionalInterface 
public interface MyInterface {
    int count = 10;         // implicit `public static final`

    public double getInterestTotal();
    default void show() {
        System.out.println("A default method in interface");
    };
}
