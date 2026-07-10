package com.edumanage.exception;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * ErrorDetails
 *
 * Plain POJO used as error response. Implemented without Lombok so it compiles
 * even if Lombok annotation processing isn't configured in the IDE.
 */
public class ErrorDetails {

    private int status;
    private String message;
    private String details;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime timestamp;

    private String path;
    private String errorCode;

    public ErrorDetails() {
    }

    public ErrorDetails(int status, String message, String details, LocalDateTime timestamp, String path, String errorCode) {
        this.status = status;
        this.message = message;
        this.details = details;
        this.timestamp = timestamp;
        this.path = path;
        this.errorCode = errorCode;
    }

    // Convenience constructor preserving older signature
    public ErrorDetails(int status, String message, String details, LocalDateTime timestamp) {
        this(status, message, details, timestamp, null, null);
    }

    // Getters and setters
    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public String getPath() { return path; }
    public void setPath(String path) { this.path = path; }

    public String getErrorCode() { return errorCode; }
    public void setErrorCode(String errorCode) { this.errorCode = errorCode; }

    // Manual builder implementation
    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final ErrorDetails instance = new ErrorDetails();

        public Builder status(int status) { instance.setStatus(status); return this; }
        public Builder message(String message) { instance.setMessage(message); return this; }
        public Builder details(String details) { instance.setDetails(details); return this; }
        public Builder timestamp(LocalDateTime timestamp) { instance.setTimestamp(timestamp); return this; }
        public Builder path(String path) { instance.setPath(path); return this; }
        public Builder errorCode(String errorCode) { instance.setErrorCode(errorCode); return this; }

        public ErrorDetails build() { return instance; }
    }

    @Override
    public String toString() {
        return "ErrorDetails{" +
                "status=" + status +
                ", message='" + message + '\'' +
                ", details='" + details + '\'' +
                ", timestamp=" + timestamp +
                ", path='" + path + '\'' +
                ", errorCode='" + errorCode + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ErrorDetails that = (ErrorDetails) o;
        return status == that.status &&
                Objects.equals(message, that.message) &&
                Objects.equals(details, that.details) &&
                Objects.equals(timestamp, that.timestamp) &&
                Objects.equals(path, that.path) &&
                Objects.equals(errorCode, that.errorCode);
    }

    @Override
    public int hashCode() { return Objects.hash(status, message, details, timestamp, path, errorCode); }

}
