package com.CustomerQueue;

public class Customer {
    private final int id;
    private final String name;
    private final String address;
    private final int requestNumber;

    public Customer(int id, String name, String address, int requestNumber) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.requestNumber = requestNumber;
    }

    @Override
    public String toString() {
        return "Customer{id=" + id
                + ", name='" + name + '\''
                + ", address='" + address + '\''
                + ", requestNumber=" + requestNumber
                + '}';
    }
}
