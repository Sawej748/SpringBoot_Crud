package com.example.Springboot_crudApplication.DTO;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class ValidationExceptionResponseDto {

    private LocalDateTime timeStamp;
    private int  statusCode;
    private String error;
    private String message;
    private String path;
    private Map<String,String> FieldErrors;

    public ValidationExceptionResponseDto(
            LocalDateTime timeStamp,
            int statusCode,
            String error,
            String message,
            String path,
            Map<String, String> fieldErrors) {

        this.timeStamp = timeStamp;
        this.statusCode = statusCode;
        this.error = error;
        this.message = message;
        this.path = path;
        this.FieldErrors = fieldErrors;
    }



    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public Map<String, String> getFieldErrors() {
        return FieldErrors;
    }

    public void setFieldErrors(Map<String, String> fieldErrors) {
        this.FieldErrors = FieldErrors;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }
}
