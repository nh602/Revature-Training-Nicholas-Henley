package com.cts.repository;

import com.cts.model.Employee;

public class EmployeeRepositoryImpl implements EmployeeRepository {
    private Employee[] employees = new Employee[5];

    private int count = 0;

    @Override
    public Employee[] findAllEmployees() {
        Employee[] result = new Employee[count];

        for (int i = 0; i < count; i++) {
            result[i] = employees[i];
        }

        return result;
    }

    @Override
    public void saveEmployee(Employee emp) {
        if (count < employees.length) {
            employees[count] = emp;
            count++;
        } else {
            System.out.println("Employee array is full!");
        }
    }
}
