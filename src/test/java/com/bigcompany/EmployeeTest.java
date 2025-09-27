package com.bigcompany;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeTest {

    @Test
    void testAddSubordinate() {
        Employee manager = new Employee(1, "Alice", "Boss", 60000, null);
        Employee worker = new Employee(2, "Bob", "Worker", 40000, 1);

        manager.addSubordinate(worker);

        assertEquals(1, manager.getSubordinates().size());
        assertEquals(worker, manager.getSubordinates().get(0));
    }

    @Test
    void testToStringFormat() {
        Employee emp = new Employee(3, "Jane", "Smith", 50000, null);
        String text = emp.toString();
        assertTrue(text.contains("Jane Smith"));
        assertTrue(text.contains("ID: 3"));
    }
}
