package com.business.exception;

/** Unchecked exception raised when a salary violates business rules. */
public class InvalidSalaryException extends RuntimeException {
    public InvalidSalaryException(String message) { super(message); }
}
