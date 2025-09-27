package com.bigcompany;

import java.util.ArrayList;
import java.util.List;

public class Employee {
    private final int id;
    private final String firstname;
    private final String lastname;
    private final double salary;
    private final Integer managerId; 
    private final List<Employee> subordinates = new ArrayList<>();

    public Employee(int id, String firstname, String lastname, double salary, Integer managerId) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.salary = salary;
        this.managerId = managerId;
    }

    public int getId() { return id; }
    public String getFirstname() { return firstname; }
    public String getLastname() { return lastname; }
    public double getSalary() { return salary; }
    public Integer getManagerId() { return managerId; }
    public List<Employee> getSubordinates() { return subordinates; }

    // Link subordinate to this manager
    public void addSubordinate(Employee e) {
        subordinates.add(e);
    }

    @Override
    public String toString() {
        return firstname + " " + lastname + " (ID: " + id + ")";
    }
}
