package com.business.service;

import com.business.exception.EmployeeNotFoundException;
import com.business.model.Employee;
import com.business.model.EmployeeRecord;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/** Business operations backed by List, Set and Map collections. */
public class EmployeeService {
    private final List<Employee> employees = new ArrayList<>();
    private final Set<Integer> employeeIds = new HashSet<>();
    private final Map<Integer, Employee> employeeById = new HashMap<>();

    public void addEmployee(Employee employee) {
        Objects.requireNonNull(employee, "Employee cannot be null.");
        if (!employeeIds.add(employee.getId())) {
            throw new IllegalArgumentException("Employee ID already exists: " + employee.getId());
        }
        employees.add(employee);
        employeeById.put(employee.getId(), employee);
    }

    public Employee findById(int id) throws EmployeeNotFoundException {
        Employee employee = employeeById.get(id);
        if (employee == null) throw new EmployeeNotFoundException("Employee not found: " + id);
        return employee;
    }

    public boolean removeEmployee(int id) throws EmployeeNotFoundException {
        Employee employee = findById(id);
        employeeById.remove(id);
        employeeIds.remove(id);
        employees.remove(employee);
        return true;
    }

    public List<EmployeeRecord> getAllEmployees() {
        return employees.stream().map(Employee::toRecord).collect(Collectors.toList());
    }

    public List<EmployeeRecord> sortBySalaryAscending() {
        return employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary))
                .map(Employee::toRecord)
                .collect(Collectors.toList());
    }

    public List<EmployeeRecord> filter(Predicate<Employee> condition) {
        Objects.requireNonNull(condition, "Filter condition cannot be null.");
        return employees.stream().filter(condition).map(Employee::toRecord).collect(Collectors.toList());
    }

    public List<EmployeeRecord> findByMinimumSalary(double minimumSalary) {
        if (!Double.isFinite(minimumSalary) || minimumSalary < 0) {
            throw new IllegalArgumentException("Minimum salary must be a finite, non-negative amount.");
        }
        return filter(employee -> employee.getSalary() >= minimumSalary);
    }

    public int getEmployeeCount() { return employees.size(); }

    public double getTotalSalaryExpense() {
        return employees.stream().mapToDouble(Employee::getSalary).sum();
    }
}
