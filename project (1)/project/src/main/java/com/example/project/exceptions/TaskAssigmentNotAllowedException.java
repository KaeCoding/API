package com.example.project.exceptions;

public class TaskAssigmentNotAllowedException extends RuntimeException {
    public TaskAssigmentNotAllowedException(String message) {
        super(message);
    }
}
