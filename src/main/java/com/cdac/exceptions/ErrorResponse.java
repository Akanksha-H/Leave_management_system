package com.cdac.exceptions;

import java.time.LocalDateTime;

public class ErrorResponse {

    private String message;
    private int statusCode;
    private LocalDateTime timestamp;

    // No-argument constructor
    public ErrorResponse() {
    }

    // 3-Argument constructor used by your GlobalExceptionHandler
    public ErrorResponse(String message, int statusCode, LocalDateTime timestamp) {
        this.message = message;
        this.statusCode = statusCode;
        this.timestamp = timestamp;
    }

    // Getters and Setters
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
