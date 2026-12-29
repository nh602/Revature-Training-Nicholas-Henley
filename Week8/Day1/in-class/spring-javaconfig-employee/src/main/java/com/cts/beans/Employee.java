package com.cts.beans;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class Employee /*implements InitializingBean, DisposableBean*/ {
    private int id;
    private String name;
    private double salary;
    
    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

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

    @Override
    public String toString() {
        return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
    }

    

    // @PostConstruct
    // public void myInitMethod() {
    //     // called before afterPropertiesSet
    //     System.out.println("The bean is initialized");
    // }

    // @PreDestroy
    // public void myDestroyMethod() {
    //     System.out.println("Spring destroyed");
    // }

    // public void afterPropertiesSet() throws Exception {
    //     System.out.println("After Property Set");
    // }

    // public void destroy() throws Exception {
    //     System.out.println(" Close all Connection");
    // }
}
