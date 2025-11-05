package com.bigcompany.service;

import com.bigcompany.model.Employee;
import java.util.*;

public class AnalyzerService {

    public List<String> findUnderpaidManagers(Collection<Employee> employees) {
        List<String> result = new ArrayList<>();
        for (Employee m : employees) {
            if (m.getSubordinates().isEmpty()) continue;

            double avg = m.getSubordinates().stream()
                    .mapToDouble(Employee::getSalary).average().orElse(0);
            double lower = avg * 1.2;
            if (m.getSalary() < lower) {
                result.add(String.format("%s (ID:%d) is underpaid by %.2f",
                        m.getName(), m.getId(), lower - m.getSalary()));
            }
        }
        return result;
    }

    public List<String> findOverpaidManagers(Collection<Employee> employees) {
        List<String> result = new ArrayList<>();
        for (Employee m : employees) {
            if (m.getSubordinates().isEmpty()) continue;

            double avg = m.getSubordinates().stream()
                    .mapToDouble(Employee::getSalary).average().orElse(0);
            double upper = avg * 1.5;
            if (m.getSalary() > upper) {
                result.add(String.format("%s (ID:%d) is overpaid by %.2f",
                        m.getName(), m.getId(), m.getSalary() - upper));
            }
        }
        return result;
    }

    public List<String> findTooLongReportingLines(Map<Integer, Employee> employees) {
        List<String> result = new ArrayList<>();

        for (Employee e : employees.values()) {
            int depth = 0;
            Integer managerId = e.getManagerId();
            while (managerId != null) {
                depth++;
                Employee m = employees.get(managerId);
                managerId = (m != null) ? m.getManagerId() : null;
            }
            if (depth > 5) { // 1 CEO + 5 levels allowed
                result.add(String.format("%s (ID:%d) has reporting line too long by %d levels",
                        e.getName(), e.getId(), depth - 5));
            }
        }
        return result;
    }
}
