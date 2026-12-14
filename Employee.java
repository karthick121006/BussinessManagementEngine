package com.business.model;

import com.business.exception.InvalidSalaryException;

/** Common employee abstraction. */
public abstract class Employee {
    private final int id;
    private String name;
    private double salary;

    protected Employee(int id, String name, double salary) {
        if (id <= 0) throw new IllegalArgumentException("Employee ID must be positive.");
        this.id = id;
        setName(name);
        setSalary(salary);
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getSalary() { return salary; }

    public void setName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Employee name cannot be empty.");
        this.name = name.trim();
    }

    public void setSalary(double salary) {
        if (!Double.isFinite(salary) || salary < 0) {
            throw new InvalidSalaryException("Salary must be a finite, non-negative amount.");
        }
        this.salary = salary;
    }

    public abstract String getRole();

    public EmployeeRecord toRecord() {
        return new EmployeeRecord(id, name, getRole(), salary);
    }

    @Override
    public String toString() {
        return "%s{id=%d, name='%s', salary=%.2f}".formatted(getRole(), id, name, salary);
    }
}
