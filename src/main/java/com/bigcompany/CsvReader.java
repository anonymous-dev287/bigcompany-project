package com.bigcompany;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class CsvReader {

    public static List<Employee> readEmployees(String filePath) throws IOException {
        List<Employee> employees = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine();
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0].trim());
                String firstname = parts[1].trim();
                String lastname = parts[2].trim();
                double salary = Double.parseDouble(parts[3].trim());
                
                // Manager ID is optional (missing for CEO)as per given in sample I/P
                Integer managerId = parts.length > 4 ? Integer.parseInt(parts[4].trim()) : null;

                employees.add(new Employee(id, firstname, lastname, salary, managerId));
            }
        }
        return employees;
    }
}
