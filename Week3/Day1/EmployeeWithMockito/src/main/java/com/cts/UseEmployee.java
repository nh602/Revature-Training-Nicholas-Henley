package com.cts;

import com.cts.repository.EmployeeRepositoryImpl;
import com.cts.service.EmployeeService;

import com.cts.model.*;

public class UseEmployee {
    public static void main(String[] args) {
        EmployeeRepositoryImpl empRepo = new EmployeeRepositoryImpl();
        EmployeeService empServ = new EmployeeService(empRepo);

        Employee e1 = new Employee(1L, "Nick", "Trainee", 10.0d);
        Employee e2 = new Employee(2L, "Nick II", "Trainee", 20.0d);

        empServ.saveEmployee(e1);
        empServ.saveEmployee(e2);

        Employee[] emps = empServ.getAllEmployees();

        for (Employee e: emps) {
            System.out.println(e);
        }
    }
}
