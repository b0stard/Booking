package com.example.demo.exception;
import java.time.LocalDateTime;

public class ApiError {
    private String message;
    private String error;
    private LocalDateTime timestamp = LocalDateTime.now();
    public ApiError(String message, String error) {
        this.message = message;
        this.error = error;
    }
    public String getMessage() {
        return message;
    }
    public String getError() {
        return error;
    }
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
