package com.cts;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeAll;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {
    static Calculator c;

    @BeforeAll
    static void setup() {
        c = new Calculator();
    }

    @Test
    void testSubtract() {
        int res = c.subtract(3, 2);
        assertEquals(1, res);
    }
    
    @Test 
    void testAdd() {        
        int res = c.add(1, 2);
        assertEquals(3, res);
    }

    @Test 
    void testMultiply() {
        int res = c.multiply(2, 3);
        assertEquals(6, res);
    }

    @Test
    void testDivide_Positive() {
        int res = c.division(20,4);
        assertEquals(5, res);
    }

    @Test
    void testDivide_Negative() {
        int res = c.division(-20, 4);
        assertEquals(-5, res);
    }

    @Test
    void testDivision_Negative_DivideByZero() {
        try {
            c.division(10, 0);
            fail("Expected ArithmeticException was not thrown");
        } catch (ArithmeticException exception) {
            assertEquals("Cannot divide by zero", exception.getMessage());
        }
    }

    @Test
    void testIsEven() {
        boolean res = c.isEven(10);
        assertTrue(res);
        assertFalse(c.isEven(3));
    }
}
