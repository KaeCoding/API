package com.example.project.exceptions;

public class TaskProjectMismatchException extends RuntimeException {
    public TaskProjectMismatchException(String message) {
        super(message);
    }
}
