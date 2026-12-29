package com.cts.beans;

public class Product {
    private final int id;
    private final String name;
    private final double price;

    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public void display() {
        System.out.println(
            "Product [id=" + id + ", name=" + name + ", price=" + price + "]");
    }
}
