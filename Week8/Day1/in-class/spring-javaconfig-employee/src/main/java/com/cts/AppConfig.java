package com.cts;

import java.util.Arrays;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.cts.beans.Department;
import com.cts.beans.Employee;
import com.cts.beans.Product;

@Configuration
public class AppConfig {
    @Bean
    public Product product1() {
        return new Product(101, "Coffee Maker", 49.99);
    }

    // create a bean
    @Bean
    public Employee emp1() {
        // Constructor Injection
        return new Employee(10, "Covfefe Cremer", 99.01);
    }

    @Bean
    public Employee emp2() {
        // Constructor Injection
        return new Employee(11, "Covfefe Stirrer", 40000.00);
    }

    @Bean
    public Employee emp3() {
        // Constructor Injection
        return new Employee(12, "Covfefe Beaner", 300000.00);
    }

    @Bean
    public Department dep1() {
        Department d = new Department();
        
        d.setId(0);
        d.setName("Coffee Cartist");
        d.setEmployees(Arrays.asList(emp1(), emp2(), emp3()));
        
        return d;
    }
}
