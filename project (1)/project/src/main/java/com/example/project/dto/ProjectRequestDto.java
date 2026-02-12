package com.example.project.dto;

import com.example.project.entity.Project;
import com.example.project.exceptions.ProjectNotFoundException;

public class ProjectRequestDto {
    private ProjectRequestDto(Project project) {
        if (null == project.getName() || project.getName().trim().length() < 3) {
            throw new RuntimeException("Name is required, min length 3");
        }
        if(  project.getDescription()  != null && project.getDescription().length() > 500){
            throw new RuntimeException("max length 500");
        }
        if(project.getStatus() == null){
            throw new RuntimeException("Status is required.");
        }

    }


}