package com.exemple.demo.application.exception;

public class UserNotFoundException extends RuntimeException {
    
    /**
     * Creates a new UserNotFoundException with the specified message
     * 
     * @param message the detail message
     */
    public UserNotFoundException(String message) {
        super(message);
    }
}