package com.example.project.dto;

import com.example.project.enums.TaskPriority;
import com.example.project.enums.TaskStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
@Getter
@Setter
public class TaskResponseDTO {

    private Long id;
    private String title;
    private String description;
    private TaskStatus status;
    private TaskPriority priority;
    private LocalDate dueDate;
    private LocalDateTime createdAt;
    private Long projectId;
    private String assignedUsername;
    private Long assignedUserId;
    private boolean overdue;

}
