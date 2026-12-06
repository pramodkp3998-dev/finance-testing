package com.finance.exception;

/** Indicates that a transaction failed a business validation rule. */
public class ValidationException extends RuntimeException {
    public ValidationException(String message) {
        super(message);
    }
}
