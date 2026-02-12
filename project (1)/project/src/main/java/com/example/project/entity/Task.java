package com.example.project.entity;

import com.example.project.enums.TaskPriority;
import com.example.project.enums.TaskStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
@Setter
@Getter
@Entity
public class Task {

    @Id
    @GeneratedValue
    private Long id;

    private String title;

    private String description;

@Enumerated(EnumType.STRING)
@Column(nullable =false)
    private TaskStatus status;

@Enumerated(EnumType.STRING)
@Column(nullable =false)
    private TaskPriority priority;

    private LocalDate dueDate;

    private LocalDateTime createdAt;
    private LocalDateTime deletedAt;
    private String delete;
private Long assignedUserId;
private LocalDateTime completedAt;
private String updatedTaskStatus;


    @ManyToOne(optional = false)
    @JoinColumn(name = "project_id", nullable = false)
    @JsonIgnore
    private Project project;

@ManyToOne(optional = true)
@JoinColumn(name = "app_users_id", nullable = true)
   private User assigneduser;


}