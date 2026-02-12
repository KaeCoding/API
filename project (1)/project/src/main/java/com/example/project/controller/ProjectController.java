package com.example.project.controller;

import com.example.project.dto.ProjectResponseDto;
import com.example.project.entity.Project;
import com.example.project.service.ProjectService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1")
public class ProjectController {


    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }




    @PostMapping("/projects")
    Project create(@RequestBody Project project) {
        return projectService.create(project);
    }

    @GetMapping("/projects")
    List<Project> getAll() {
        return projectService.getAll();
    }

    @GetMapping("/projects/{id}")
    Project getById(@PathVariable Long id) {
        return projectService.getById(id);
    }

    @PutMapping("/projects/{id}")
    Project update(@RequestBody Project project, @PathVariable Long id) {
        projectService.getById(id);
        project.setName(project.getName());
        project.setDescription(project.getDescription());
        project.setStatus(project.getStatus());
        return projectService.update(id, project);

    }

    @DeleteMapping("/projects/{id}")
    void delete(@PathVariable Long id) {
       projectService.delete(id);
    }

   @PostMapping("/projects/{projectId}/status")
   ResponseEntity<ProjectResponseDto> updateProjectStatus(@PathVariable Long projectId, @RequestParam String status){
        ProjectResponseDto response = projectService.updateProjectStatus(projectId, status);
   return ResponseEntity.ok(response);
   }}


