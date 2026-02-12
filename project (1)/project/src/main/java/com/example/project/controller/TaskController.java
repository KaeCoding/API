package com.example.project.controller;


import com.example.project.dto.TaskRequestDTO;
import com.example.project.dto.TaskResponseDTO;
import com.example.project.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/projects")
public class TaskController {

    public final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping("/{projectId}/tasks")
    TaskResponseDTO createTask(@PathVariable Long projectId, @RequestBody TaskRequestDTO dto) {
        return taskService.createTask(projectId, dto);
    }
    @GetMapping("/{projectId}/tasks{taskId}")
    List<TaskResponseDTO> getTasks(@PathVariable Long projectId){
        return taskService.getAllTasksByProjectId(projectId);
    }
    @GetMapping("/{projectId}/tasks")
    TaskResponseDTO getTaskById(@PathVariable Long projectId, Long taskId ){
       return taskService.getTaskById(projectId, taskId);
    }
//    @PutMapping("/{projectId}/tasks")
//    TaskResponseDTO updateTask (@RequestBody TaskResponseDTO dto, @PathVariable Long projectId ){
//        taskService.getTaskById(dto.getProjectId(), projectId);
//        dto.setTitle(dto.getTitle());
//        dto.setDescription(dto.getDescription());
//        dto.setStatus(dto.getStatus());
//        dto.setPriority(dto.getPriority());
//       return taskService.updateTask(projectId, dto);
//
//    }
    @DeleteMapping("/{projectId}/tasks/{taskId}")
   void deleteTask(@PathVariable Long projectId, Long taskId){
        taskService.deleteTask(projectId, taskId);
    }

    @PutMapping("{projectId}/tasks/assignee/{userId}")
    TaskResponseDTO assignTask(@PathVariable Long userId, @PathVariable Long taskId, @PathVariable Long projectId){
        return taskService.assignUser(userId, taskId, projectId);
    }
    @DeleteMapping("/{projectId}/tasks/{taskId}/asignee/{userId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void removeAssigment(@PathVariable Long projectId,@PathVariable Long taskId,@PathVariable Long userId){
        taskService.removeAssigment(projectId,taskId,userId);
    }

}