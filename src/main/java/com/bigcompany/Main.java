/*
ASSUMPTIONS:
1. CEO is the only employee without a managerID in the CSV.
2. Salary rules are checked only against direct subordinates.
3. Reporting line depth counts only managers directly up to the CEO.
4. Each employee ID is unique, and if managerID is present, that manager exists.
5. Input CSV is well-formed. program exit if file not found or not structured properly.
6. Salaries and differences are displayed with two decimal places.
*/

package com.bigcompany;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        String csvPath;
        if (args.length == 0) {
            csvPath = Main.class.getClassLoader().getResource("employees.csv").getPath();
           
        } else {
            csvPath = args[0];
        }

        try {
            List<Employee> employees = CsvReader.readEmployees(csvPath);
            Analyzer analyzer = new Analyzer(employees);

            System.out.println(" *****Salary Analysis*****");
            analyzer.analyzeSalaries();

            System.out.println("\n *****Reporting Line Analysis***** ");
            analyzer.analyzeReportingLines();

        } catch (Exception e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }
}

