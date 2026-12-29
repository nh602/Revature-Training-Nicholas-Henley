package com.cts.entity;

public class Product {
    private int id;
    private String pName;
    private Double price;
    
    public Product() {}

    public Product(int id, String pName, Double price) {
        this.id = id;
        this.pName = pName;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPname() {
        return pName;
    }

    public void setpName(String pName) {
        this.pName = pName;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}
