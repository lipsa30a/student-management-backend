package com.edumanage.exception;

/**
 * ResourceNotFoundException
 * 
 * Custom exception thrown when a requested resource (Student, Course, etc.) is not found
 * in the database. This is an unchecked exception that extends RuntimeException.
 * 
 * @author EduManage System
 * @version 1.0
 * @since 2026-07-07
 */
public class ResourceNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * Constructs a new ResourceNotFoundException with the specified detail message.
     * 
     * @param message the detail message
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }

    /**
     * Constructs a new ResourceNotFoundException with the specified detail message and cause.
     * 
     * @param message the detail message
     * @param cause the cause of the exception
     */
    public ResourceNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Constructs a new ResourceNotFoundException with the specified cause.
     * 
     * @param cause the cause of the exception
     */
    public ResourceNotFoundException(Throwable cause) {
        super(cause);
    }
}
