package com.edumanage.exception;

// Using explicit SLF4J logger instead of Lombok's @Slf4j to avoid relying on Lombok annotation processing
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * GlobalExceptionHandler
 * 
 * This class provides centralized exception handling across the entire application.
 * It intercepts exceptions thrown by controllers and returns standardized error responses.
 * 
 * @author EduManage System
 * @version 1.0
 * @since 2026-07-07
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
     * Handle ResourceNotFoundException
     * 
     * @param ex the ResourceNotFoundException
     * @param request the WebRequest
     * @return ResponseEntity with error details
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorDetails> handleResourceNotFoundException(
            ResourceNotFoundException ex,
            WebRequest request) {
        
        log.error("Resource not found: {}", ex.getMessage());
        
        ErrorDetails errorDetails = ErrorDetails.builder()
                .status(HttpStatus.NOT_FOUND.value())
                .message("Resource Not Found")
                .details(ex.getMessage())
                .timestamp(LocalDateTime.now())
                .path(request.getDescription(false).replace("uri=", ""))
                .errorCode("RESOURCE_NOT_FOUND")
                .build();
        
        return new ResponseEntity<>(errorDetails, HttpStatus.NOT_FOUND);
    }

    /**
     * Handle IllegalArgumentException
     * 
     * @param ex the IllegalArgumentException
     * @param request the WebRequest
     * @return ResponseEntity with error details
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorDetails> handleIllegalArgumentException(
            IllegalArgumentException ex,
            WebRequest request) {
        
        log.error("Invalid argument: {}", ex.getMessage());
        
        ErrorDetails errorDetails = ErrorDetails.builder()
                .status(HttpStatus.BAD_REQUEST.value())
                .message("Invalid Request")
                .details(ex.getMessage())
                .timestamp(LocalDateTime.now())
                .path(request.getDescription(false).replace("uri=", ""))
                .errorCode("INVALID_ARGUMENT")
                .build();
        
        return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);
    }

    /**
     * Handle MethodArgumentNotValidException (Bean Validation errors)
     * 
     * @param ex the MethodArgumentNotValidException
     * @param request the WebRequest
     * @return ResponseEntity with validation error details
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorDetails> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException ex,
            WebRequest request) {
        
        log.error("Validation error occurred");
        
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage())
        );
        
        String errorMessage = errors.values().stream()
                .reduce((e1, e2) -> e1 + ", " + e2)
                .orElse("Validation failed");
        
        ErrorDetails errorDetails = ErrorDetails.builder()
                .status(HttpStatus.BAD_REQUEST.value())
                .message("Validation Error")
                .details(errorMessage)
                .timestamp(LocalDateTime.now())
                .path(request.getDescription(false).replace("uri=", ""))
                .errorCode("VALIDATION_FAILED")
                .build();
        
        return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);
    }

    /**
     * Handle IllegalStateException
     * 
     * @param ex the IllegalStateException
     * @param request the WebRequest
     * @return ResponseEntity with error details
     */
    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<ErrorDetails> handleIllegalStateException(
            IllegalStateException ex,
            WebRequest request) {
        
        log.error("Illegal state: {}", ex.getMessage());
        
        ErrorDetails errorDetails = ErrorDetails.builder()
                .status(HttpStatus.CONFLICT.value())
                .message("Invalid State")
                .details(ex.getMessage())
                .timestamp(LocalDateTime.now())
                .path(request.getDescription(false).replace("uri=", ""))
                .errorCode("ILLEGAL_STATE")
                .build();
        
        return new ResponseEntity<>(errorDetails, HttpStatus.CONFLICT);
    }

    /**
     * Handle NumberFormatException
     * 
     * @param ex the NumberFormatException
     * @param request the WebRequest
     * @return ResponseEntity with error details
     */
    @ExceptionHandler(NumberFormatException.class)
    public ResponseEntity<ErrorDetails> handleNumberFormatException(
            NumberFormatException ex,
            WebRequest request) {
        
        log.error("Number format error: {}", ex.getMessage());
        
        ErrorDetails errorDetails = ErrorDetails.builder()
                .status(HttpStatus.BAD_REQUEST.value())
                .message("Invalid Number Format")
                .details("The provided value is not in the correct number format")
                .timestamp(LocalDateTime.now())
                .path(request.getDescription(false).replace("uri=", ""))
                .errorCode("INVALID_NUMBER_FORMAT")
                .build();
        
        return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);
    }

    /**
     * Handle NullPointerException
     * 
     * @param ex the NullPointerException
     * @param request the WebRequest
     * @return ResponseEntity with error details
     */
    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<ErrorDetails> handleNullPointerException(
            NullPointerException ex,
            WebRequest request) {
        
        log.error("Null pointer exception: {}", ex.getMessage(), ex);
        
        ErrorDetails errorDetails = ErrorDetails.builder()
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .message("Internal Server Error")
                .details("An unexpected error occurred while processing your request")
                .timestamp(LocalDateTime.now())
                .path(request.getDescription(false).replace("uri=", ""))
                .errorCode("INTERNAL_ERROR")
                .build();
        
        return new ResponseEntity<>(errorDetails, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    /**
     * Handle all other exceptions
     * 
     * @param ex the Exception
     * @param request the WebRequest
     * @return ResponseEntity with error details
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDetails> handleGlobalException(
            Exception ex,
            WebRequest request) {
        
        log.error("An unexpected error occurred: {}", ex.getMessage(), ex);
        
        ErrorDetails errorDetails = ErrorDetails.builder()
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .message("Internal Server Error")
                .details(ex.getMessage() != null ? ex.getMessage() : "An unexpected error occurred")
                .timestamp(LocalDateTime.now())
                .path(request.getDescription(false).replace("uri=", ""))
                .errorCode("INTERNAL_ERROR")
                .build();
        
        return new ResponseEntity<>(errorDetails, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
