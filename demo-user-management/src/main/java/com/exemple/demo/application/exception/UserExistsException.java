package com.exemple.demo.application.exception;

public class UserExistsException extends RuntimeException {
    
    /**
     * Creates a new UserExistsException with the specified message
     * 
     * @param message the detail message
     */
    public UserExistsException(String message) {
        super(message);
    }
}