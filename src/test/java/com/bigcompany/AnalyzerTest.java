package com.bigcompany;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AnalyzerTest {

    private Employee ceo, m1, m2, worker;

    @BeforeEach
    void setUp() {
        ceo = new Employee(1, "CEO", "Top", 100000, null);
        m1 = new Employee(2, "Manager", "One", 60000, 1);
        m2 = new Employee(3, "Manager", "Two", 30000, 2);
        worker = new Employee(4, "Worker", "Joe", 20000, 3);

        List<Employee> employees = Arrays.asList(ceo, m1, m2, worker);
        new Analyzer(employees); 
    }

    @Test
    void testCountManagersDepth() {
        List<Employee> employees = Arrays.asList(ceo, m1, m2, worker);
        Analyzer analyzer = new Analyzer(employees);

        int depth = analyzer.countManagers(worker);
        assertEquals(3, depth); 
    }

    @Test
    void testManagerSalaryTooLow() {
        Employee manager = new Employee(10, "Josh", "Pay", 30000, null);
        Employee s1 = new Employee(11, "Salt", "Fs", 25000, 10);
        Employee s2 = new Employee(12, "Kate", "Ellyse", 25000, 10);
        manager.addSubordinate(s1);
        manager.addSubordinate(s2);

        double avg = (25000 + 25000) / 2.0;
        double minAllowed = avg * 1.2; 

        assertEquals(minAllowed, manager.getSalary());
    }

    @Test
    void testManagerSalaryTooHigh() {
        Employee manager = new Employee(20, "David", "Sun", 100000, null);
        Employee s1 = new Employee(21, "Max", "Hyss", 20000, 20);
        manager.addSubordinate(s1);

        double avg = 20000;
        double maxAllowed = avg * 1.5; 
        assertTrue(manager.getSalary() > maxAllowed);
    }
}
