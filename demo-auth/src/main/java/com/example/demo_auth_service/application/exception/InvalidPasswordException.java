package com.example.demo_auth_service.application.exception;

public class InvalidPasswordException extends RuntimeException {
    /**
     * Constructs a new InvalidPasswordException with the specified detail message.
     * 
     * @param message The detail message
     */
    public InvalidPasswordException(String message) {
        super(message);
    }

    /**
     * Constructs a new InvalidPasswordException with the specified detail message and cause.
     * 
     * @param message The detail message
     * @param cause The cause of the exception
     */
    public InvalidPasswordException(String message, Throwable cause) {
        super(message, cause);
    }
}