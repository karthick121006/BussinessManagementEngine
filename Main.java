package com.business;

import com.business.exception.EmployeeNotFoundException;
import com.business.model.Developer;
import com.business.model.Manager;
import com.business.service.EmployeeService;

public class Main {
    public static void main(String[] args) {
        EmployeeService service = new EmployeeService();

        service.addEmployee(new Manager(101, "Ananya", 65000, 5));
        service.addEmployee(new Developer(102, "Rahul", 52000, "Java"));
        service.addEmployee(new Developer(103, "Meena", 58000, "Python"));

        System.out.println("=== BUSINESS MANAGEMENT ENGINE ===");
        System.out.println("All employees:");
        service.getAllEmployees().forEach(System.out::println);

        System.out.println("\nEmployees sorted by salary:");
        service.sortBySalaryAscending().forEach(System.out::println);

        System.out.println("\nEmployees earning at least 55000:");
        service.findByMinimumSalary(55000).forEach(System.out::println);

        System.out.printf("\nTotal salary expense: %.2f%n", service.getTotalSalaryExpense());

        try {
            System.out.println("\nEmployee 102: " + service.findById(102));
        } catch (EmployeeNotFoundException exception) {
            System.err.println("Business error: " + exception.getMessage());
        }
    }
}
