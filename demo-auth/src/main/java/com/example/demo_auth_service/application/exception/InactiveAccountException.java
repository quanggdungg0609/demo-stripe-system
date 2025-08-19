package com.example.demo_auth_service.application.exception;

public class InactiveAccountException extends RuntimeException {
    /**
     * Constructs a new InactiveAccountException with the specified detail message.
     * 
     * @param message The detail message
     */
    public InactiveAccountException(String message) {
        super(message);
    }

    /**
     * Constructs a new InactiveAccountException with the specified detail message and cause.
     * 
     * @param message The detail message
     * @param cause The cause of the exception
     */
    public InactiveAccountException(String message, Throwable cause) {
        super(message, cause);
    }
}