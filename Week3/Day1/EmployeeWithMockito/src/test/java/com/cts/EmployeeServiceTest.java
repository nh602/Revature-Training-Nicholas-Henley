package com.cts;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.cts.model.*;
import com.cts.repository.*;
import com.cts.service.*;

public class EmployeeServiceTest {

    @Mock 
    private EmployeeRepository empRepo;

    @InjectMocks 
    private EmployeeService empService;

    @BeforeEach 
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testFindAllEmployees() {
        Employee e1 = new Employee(1L, "Malcolm", "Trainee", 10.0d);
        Employee e2 = new Employee(2L, "Malcolm II", "Trainee", 10.0d);

        Employee[] emps = {e1, e2};

        when(empRepo.findAllEmployees()).thenReturn(emps);

        Employee[] result = empService.getAllEmployees();

        assertNotNull(result);
        assertEquals(2, result.length);
        assertEquals(e1, result[0]);
        assertEquals(e2, result[1]);
        assertEquals("Malcolm", result[0].getName());
        assertEquals("Malcolm II", result[1].getName());
    }

    @Test
    public void testSaveEmployee() {
        Employee e1 = new Employee( 1L, "Malcolm", "Trainee", 10.0d);

        empService.saveEmployee(e1);

        verify (empRepo, times(1)).saveEmployee(e1);
    }
}
