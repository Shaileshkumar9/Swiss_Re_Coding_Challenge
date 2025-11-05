package com.bigcompany.repository;

import com.bigcompany.model.Employee;
import java.io.*;
import java.util.*;

public class EmployeeRepository {

    public Map<Integer, Employee> loadEmployees(String filePath) throws IOException {
        Map<Integer, Employee> employees = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine(); // skip header
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0].trim());
                String first = parts[1].trim();
                String last = parts[2].trim();
                double salary = Double.parseDouble(parts[3].trim());
                Integer managerId = parts.length > 4 && !parts[4].trim().isEmpty()
                        ? Integer.parseInt(parts[4].trim())
                        : null;
                employees.put(id, new Employee(id, first, last, salary, managerId));
            }
        }

        // build hierarchy
        for (Employee e : employees.values()) {
            if (e.getManagerId() != null) {
                Employee manager = employees.get(e.getManagerId());
                if (manager != null) {
                    manager.getSubordinates().add(e);
                }
            }
        }
        return employees;
    }
}
