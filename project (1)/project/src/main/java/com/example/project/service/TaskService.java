package com.example.project.service;

import com.example.project.dto.TaskRequestDTO;
import com.example.project.dto.TaskResponseDTO;
import jakarta.transaction.Transactional;

import java.util.List;

public interface TaskService {
    TaskResponseDTO createTask(Long projectId, TaskRequestDTO dto);

    TaskResponseDTO getTaskById(Long projectId, Long taskId);
    TaskResponseDTO updateTask(Long projectId, Long taskId, TaskResponseDTO dto);
    void deleteTask(Long projectId, Long taskId);
    List<TaskResponseDTO> getAllTasksByProjectId(Long id);
    TaskResponseDTO removeUser(Long projectId, Long taskId);

    TaskResponseDTO assignUser(Long userId, Long taskId, Long projectId);

    @Transactional
    TaskResponseDTO updateTaskStatus(String newStatus, Long taskId, Long projectId);

    void removeAssigment(Long projectId, Long taskId, Long userId);



}
