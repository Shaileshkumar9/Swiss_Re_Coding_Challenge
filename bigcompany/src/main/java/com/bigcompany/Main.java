package com.bigcompany;

import com.bigcompany.model.Employee;
import com.bigcompany.repository.EmployeeRepository;
import com.bigcompany.service.AnalyzerService;

import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        if (args.length == 0) {
            System.err.println("Usage: java -jar bigcompany.jar <path_to_csv>");
            System.exit(1);
        }

        EmployeeRepository repo = new EmployeeRepository();
        Map<Integer, Employee> employees = repo.loadEmployees(args[0]);

        AnalyzerService analyzer = new AnalyzerService();

        System.out.println("UNDERPAID MANAGERS:");
        analyzer.findUnderpaidManagers(employees.values()).forEach(System.out::println);

        System.out.println("\nOVERPAID MANAGERS:");
        analyzer.findOverpaidManagers(employees.values()).forEach(System.out::println);

        System.out.println("\nTOO LONG REPORTING LINES:");
        analyzer.findTooLongReportingLines(employees).forEach(System.out::println);
    }
}
