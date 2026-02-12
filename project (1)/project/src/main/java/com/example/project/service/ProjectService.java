package com.example.project.service;

import com.example.project.dto.ProjectResponseDto;
import com.example.project.entity.Project;

import java.util.List;

public interface ProjectService {



    Project create(Project project);
List<Project> getAll();
Project getById(Long id);
Project update(Long id, Project project);
void delete(Long id);
Project totalTasks();
Project doneTasks();
Project completionPercent();
ProjectResponseDto updateProjectStatus(Long projectId, String status);
ProjectResponseDto getProjectStatus(Long projectId);
}




