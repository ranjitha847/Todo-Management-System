package com.todo.app.Entity;

import lombok.Data;

import java.io.Serializable;

@Data
public class SuccessResponse<T> implements Serializable {
    private int statusCode;
    private String message;
    private T data;

    public SuccessResponse() {}

    public SuccessResponse(int statusCode, String message, T data) {
        this.statusCode = statusCode;
        this.message = message;
        this.data = data;
    }

    public SuccessResponse(int statusCode, String message) {
        this(statusCode, message, null);
    }

    // Getters and Setters
    public int getStatusCode() {
        return statusCode;
    }
    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }
    public void setData(T data) {
        this.data = data;
    }
}
