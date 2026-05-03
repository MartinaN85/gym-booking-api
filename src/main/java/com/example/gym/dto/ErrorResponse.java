package com.example.gym.dto;

import java.time.LocalDateTime;

public class ErrorResponse {

    private final String error;
    private final int status;
    private final LocalDateTime timestamp = LocalDateTime.now();
    private String path;

    public ErrorResponse(String error, int status) {
        this.error = error;
        this.status = status;
    }

    public String getError() {
        return error;
    }

    public int getStatus() {
        return status;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }
}
