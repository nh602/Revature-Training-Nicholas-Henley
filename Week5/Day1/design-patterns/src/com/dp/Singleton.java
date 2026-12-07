package com.dp;

public class Singleton {
    private static Singleton instance;

    private Singleton() {
        System.out.println("Singleton object created");
    }

    public static Singleton getInstance() {
        if(instance == null) {
            instance = new Singleton();
        }
        return instance;
    }

    public static void display() {
        System.out.println("Hello from singleton class");
    }
}