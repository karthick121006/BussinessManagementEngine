package com.business.model;

/** Immutable Java record used for employee data transfer/reporting. */
public record EmployeeRecord(int id, String name, String role, double salary) {
    public EmployeeRecord {
        if (id <= 0) throw new IllegalArgumentException("ID must be positive.");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name is required.");
        if (role == null || role.isBlank()) throw new IllegalArgumentException("Role is required.");
        if (!Double.isFinite(salary) || salary < 0) throw new IllegalArgumentException("Salary must be non-negative.");
    }
}
