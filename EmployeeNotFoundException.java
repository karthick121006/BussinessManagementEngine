package com.business.exception;

/** Checked exception raised when a requested employee does not exist. */
public class EmployeeNotFoundException extends Exception {
    public EmployeeNotFoundException(String message) { super(message); }
}
