package com.example.project.dto;

import com.example.project.enums.TaskPriority;
import com.example.project.enums.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
@Getter
@Setter
public class TaskRequestDTO {
    @NotBlank(message = "Title is required")
    private String title;
    private String description;

    @NotNull(message = "Status is required")
    private TaskStatus status;

    @NotNull(message = "Priority is required")
    private TaskPriority priority;

    private LocalDate dueDate;

  private Long id;
  private Long assignedUserId;
  private String assignedUsername;
}
