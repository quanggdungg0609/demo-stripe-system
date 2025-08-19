package com.exemple.demo.application.exception;

/**
 * Exception thrown when authentication operations fail
 */
public class AuthenticationException extends RuntimeException {
    
    /**
     * Creates a new AuthenticationException with the specified message
     * 
     * @param message the detail message
     */
    public AuthenticationException(String message) {
        super(message);
    }
    
    /**
     * Creates a new AuthenticationException with the specified message and cause
     * 
     * @param message the detail message
     * @param cause the cause of the exception
     */
    public AuthenticationException(String message, Throwable cause) {
        super(message, cause);
    }
}