package com.example.project.service;

import com.example.project.dto.ProjectResponseDto;
import com.example.project.entity.Project;
import com.example.project.enums.TaskStatus;
import com.example.project.exceptions.ProjectCompletionNotAllowedException;
import com.example.project.exceptions.ProjectNotFoundException;
import com.example.project.repository.ProjectRepository;
import com.example.project.repository.TaskRepository;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProjectServiceImpl implements ProjectService {

    @Getter
    private final ProjectRepository projectRepository;
private final TaskRepository taskRepository;

    public ProjectServiceImpl(ProjectRepository projectRepository, TaskRepository taskRepository) {
        this.projectRepository = projectRepository;
        this.taskRepository = taskRepository;
    }





    public Project create(Project project) {
//        Project created = new Project();
//        created.setCreatedAt(project.getCreatedAt());
//        created.setName(project.getName());
//        created.setDescription(project.getDescription());
//        created.setStatus(project.getStatus());
        project.setCreatedAt(LocalDateTime.now());
        return projectRepository.save(project);

    }

    public List<Project> getAll() {

        return projectRepository.findAll();
    }

    public Project getById(Long id) {
        return projectRepository.findById(id).orElseThrow(() -> new ProjectNotFoundException(" Project not found"));
    }

    public Project update(Long id, Project project) {
        Project present = getById(id);
        present.setName(project.getName());
        present.setDescription(project.getDescription());
        present.setStatus(project.getStatus());
        return projectRepository.save(present);
    }

    public void delete(Long id) {
        projectRepository.delete(getById(id));
    }

    @Override
    public Project totalTasks() {
        return null;
    }

    @Override
    public Project doneTasks() {
        return null;
    }

    @Override
    public Project completionPercent() {
        return null;
    }


    public ProjectResponseDto getProjectStatus(Long projectId){
        long totalTasks = taskRepository.countByProjectId(projectId);
        long doneTasks = taskRepository.countByProjectIdAndStatus(projectId, String.valueOf(TaskStatus.DONE));
        int completionPercent = 0;
        if (totalTasks > 0 ){
            completionPercent = (int) (((double) doneTasks/ totalTasks)*100);
        }
        return new ProjectResponseDto(totalTasks,doneTasks, completionPercent);
    }

    public ProjectResponseDto updateProjectStatus(Long projectId, String status) {
        long total = taskRepository.countByProjectId(projectId);
        long done = taskRepository.countByProjectIdAndStatus(projectId, "DONE");
        int percent = (total > 0) ? (int) (((double) done / total) * 100) : 0;

        if ("DONE".equals(status)) {
            if (total != done) {
                throw new ProjectCompletionNotAllowedException("Cannot complete project some tasks still pending");
            }
        }
        return new ProjectResponseDto(total, done, percent);
    }
}






