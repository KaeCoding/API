package com.example.project.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProjectResponseDto {
private Long totalTasks;
private String status;
private int completionPercent;
private long doneTasks;
private long total;
private long done;
private int percent;


public ProjectResponseDto(long totalTasks, long doneTasks, int completionPercent){
    this.totalTasks = totalTasks;
    this.doneTasks = doneTasks;
    this.completionPercent = completionPercent;
}
}
