package com.bigcompany;

import java.util.*;

public class Analyzer {
	
	/* Added more sample employees to the CSV so all rules can be covered */
	
    private final Map<Integer, Employee> employeeMap = new HashMap<>();
    private Employee ceo;

    public Analyzer(List<Employee> employees) {
        for (Employee e : employees) {
            employeeMap.put(e.getId(), e);
        }
        buildHierarchy();
    }

    private void buildHierarchy() {
        for (Employee e : employeeMap.values()) {
            if (e.getManagerId() == null) {
                ceo = e;
            } else {
                Employee manager = employeeMap.get(e.getManagerId());
                if (manager != null) {
                    manager.addSubordinate(e);
                }
            }
        }
    }

    public void analyzeSalaries() {
        for (Employee manager : employeeMap.values()) {
            if (!manager.getSubordinates().isEmpty()) {
                double avg = manager.getSubordinates().stream()
                        .mapToDouble(Employee::getSalary)
                        .average().orElse(0);

                double minAllowed = avg * 1.2; // 20% higher than average
                double maxAllowed = avg * 1.5; // 50% higher than average

                if (manager.getSalary() < minAllowed) {
                    System.out.printf("Manager %s earns %.2f but should earn at least %.2f → less by %.2f%n",
                            manager, manager.getSalary(), minAllowed, minAllowed - manager.getSalary());
                } else if (manager.getSalary() > maxAllowed) {
                    System.out.printf("Manager %s earns %.2f but should earn at most %.2f → more by %.2f%n",
                            manager, manager.getSalary(), maxAllowed, manager.getSalary() - maxAllowed);
                }
            }
        }
    }

    public void analyzeReportingLines() {
        for (Employee e : employeeMap.values()) {
            if (e == ceo) continue;
            int depth = countManagers(e);
            if (depth > 4) {
                System.out.printf("Employee %s has %d managers → TOO LONG by %d%n",
                        e, depth, depth - 4);
            }
        }
    }

    protected int countManagers(Employee e) {
        int depth = 0;
        Integer mgrId = e.getManagerId();
        while (mgrId != null) {
            depth++;
            Employee mgr = employeeMap.get(mgrId);
            if (mgr == null) break;
            mgrId = mgr.getManagerId();
        }
        return depth;
    }
}
