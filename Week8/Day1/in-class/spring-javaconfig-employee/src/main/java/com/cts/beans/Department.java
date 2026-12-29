package com.cts.beans;

import java.util.List;

public class Department {
    private int id;
    private String name;
    private List<Employee> employees;

    public Department() {}
    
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
    public List<Employee> getEmployees() {
        return employees;
    }
    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public void display() {
        System.out.println("Department [id=" + id + ", name=" + name + ", employees=" + employees + "]");
    }
}
