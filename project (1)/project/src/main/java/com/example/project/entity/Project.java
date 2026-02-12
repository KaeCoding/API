package com.example.project.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity
public class Project {


    @Id
    @GeneratedValue
    private Long id;

    private String name;
    private String description;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime deletedAt;
    private String delete;


    public Project() {
        this.name = name;
        this.description = description;

    }

    @OneToMany(
            mappedBy = "project",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private Set<Task> tasks = new HashSet<>();


}
