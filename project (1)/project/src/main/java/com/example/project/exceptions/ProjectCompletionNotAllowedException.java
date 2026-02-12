package com.example.project.exceptions;

public class ProjectCompletionNotAllowedException extends RuntimeException {
    public ProjectCompletionNotAllowedException(String message) {
        super(message);
    }
}
