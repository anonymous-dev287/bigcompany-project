package com.bigcompany;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

class CsvReaderTest {

    @Test
    void testReadEmployees() throws IOException {
        String filePath = "test_employees.csv";
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write("id,firstname,lastname,salary,managerID\n");
            writer.write("1,John,Doe,60000,\n");
            writer.write("2,Mary,Jane,40000,1\n");
        }

        List<Employee> employees = CsvReader.readEmployees(filePath);

        assertEquals(2, employees.size());

        Employee ceo = employees.get(0);
        assertEquals("John", ceo.getFirstname());
        assertNull(ceo.getManagerId());

        Employee worker = employees.get(1);
        assertEquals(1, worker.getManagerId());
    }
}
