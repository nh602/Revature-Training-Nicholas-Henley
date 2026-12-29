package com.cts.beans;

public class Employee {
    private int id;
    private String name;
    private double salary;
    
    /*
    Constructor Injection
    */
    // public Employee(int id, String name, double salary) {
    //     this.id = id;
    //     this.name = name;
    //     this.salary = salary;
    // }


    // Setter Injection
    public Employee() {}

    public void display() {
        System.out.println("Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]");
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void myInitMethod() {
        System.out.println("The bean is initialized");
    }

    public void myDestroyMethod() {
        System.out.println("Spring destroyed");
    }
}
