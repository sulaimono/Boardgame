package com.javaproject.beans;

public class ErrorMessage {
    private String message;

    // Add this custom constructor manually:
    public ErrorMessage(String message) {
        this.message = message;
    }

    // Keep an empty default constructor just in case:
    public ErrorMessage() {}

    public String getMessage() { return this.message; }
    public void setMessage(String message) { this.message = message; }
}
