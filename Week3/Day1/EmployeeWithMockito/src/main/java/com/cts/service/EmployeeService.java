package com.cts.service;

import com.cts.repository.EmployeeRepository;
import com.cts.model.*;

public class EmployeeService {
    private final EmployeeRepository empRepo;

    public EmployeeService( EmployeeRepository empRepo) {
        this.empRepo = empRepo;
    }

    public Employee[] getAllEmployees() {
        return empRepo.findAllEmployees();
    }

    public void saveEmployee(Employee emp) {
        empRepo.saveEmployee(emp);
    }
}
