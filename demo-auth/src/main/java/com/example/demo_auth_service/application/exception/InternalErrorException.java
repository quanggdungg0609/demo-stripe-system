package com.example.demo_auth_service.application.exception;

public class InternalErrorException extends RuntimeException {
    public InternalErrorException(String message, Throwable cause) {
        super(message, cause);
    }
}
