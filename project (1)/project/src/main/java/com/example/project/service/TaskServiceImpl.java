package com.example.project.service;

import com.example.project.dto.TaskRequestDTO;
import com.example.project.dto.TaskResponseDTO;
import com.example.project.entity.Project;
import com.example.project.entity.Task;
import com.example.project.entity.User;
import com.example.project.enums.TaskStatus;
import com.example.project.exceptions.*;
import com.example.project.repository.ProjectRepository;
import com.example.project.repository.TaskRepository;
import com.example.project.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {


    private final TaskRepository taskRepository;

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public TaskServiceImpl(TaskRepository taskRepository, ProjectRepository projectRepository, UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
    }

    @Override
    public TaskResponseDTO createTask(Long projectId, TaskRequestDTO dto) {
        Project project = projectRepository.findById(projectId).orElseThrow();

        Task task = new Task();
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setPriority(dto.getPriority());
        task.setStatus(dto.getStatus());
        task.setDueDate(dto.getDueDate());
        task.setCreatedAt(LocalDateTime.now());
        task.setProject(project);

        Task saved = taskRepository.save(task);
        return mapToResponse(saved);

    }

    @Override
    public TaskResponseDTO getTaskById(Long projectId, Long taskId) {
        Task task = taskRepository.findById(taskId).orElseThrow(() -> new TaskNotFound("Task not found"));
        if (!task.getProject().getId().equals(projectId)) {
            throw new TaskProjectMismatchException("Task does not belong to the project");
        }
        return mapToResponse(task);
    }

    @Override
    public TaskResponseDTO updateTask(Long projectId, Long taskId, TaskResponseDTO dto) {
        Task task = taskRepository.findById(taskId).orElseThrow(() -> new TaskNotFound("Task not found"));
        if (!task.getProject().getId().equals(projectId)) {
            throw new TaskProjectMismatchException("Task does not belong to this project");
        }

        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setStatus(dto.getStatus());
        task.setPriority(dto.getPriority());
        task.setDueDate(dto.getDueDate());

        Task updated = taskRepository.save(task);
        return mapToResponse(updated);
    }

    @Override
    public void deleteTask(Long projectId, Long taskId) {
        Task task = taskRepository.findById(taskId).orElseThrow(() -> new TaskNotFound("Task not found"));
        if (!task.getProject().getId().equals(projectId)) {
            throw new TaskProjectMismatchException("Task doesnt belong to a project");
        }
        taskRepository.delete(task);
    }

    @Override
    public List<TaskResponseDTO> getAllTasksByProjectId(Long projectId) {
        return taskRepository.findAllByProjectId(projectId).stream().map(this::mapToResponse).toList();
    }


    @Override
    public TaskResponseDTO removeUser(Long projectId, Long taskId) {
        Task task = taskRepository.findByIdAndProjectId(taskId, projectId).orElseThrow(() -> new ResourceNotFoundException("Task not found"));
        if ("DONE".equalsIgnoreCase(String.valueOf(task.getStatus()))) {
            throw new TaskAssigmentNotAllowedException("Cant remove assigment from completed task");
        }
        task.setAssigneduser(null);
        taskRepository.save(task);
        return mapToResponse(task);
    }

    @Override
    public TaskResponseDTO assignUser(Long userId, Long taskId, Long projectId) {
        Task task = taskRepository.findByIdAndProjectId(taskId, projectId).orElseThrow(() -> new ResourceNotFoundException("Task Not Found"));

        if (task.getDeletedAt() != null) {
            throw new TaskAssigmentNotAllowedException("Cant assign user to a deleted task");
        }
        if ("DONE".equalsIgnoreCase(String.valueOf(task.getStatus()))) {
            throw new TaskAssigmentNotAllowedException("Cant change assignment of a completed task");
        }
        User user = userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException("User not found"));
        task.setAssigneduser(user);
        Task savedTask = taskRepository.save(task);
        return mapToResponse(savedTask);
    }

    @Transactional
    @Override
    public TaskResponseDTO updateTaskStatus(String newStatus, Long taskId, Long projectId) {
        Task task = taskRepository.findByIdAndProjectId(taskId, projectId).orElseThrow(() -> new ResourceNotFoundException("Task not found"));

        if ("DONE".equalsIgnoreCase(newStatus) && task.getAssigneduser() == null) {
            throw new TaskAssigmentNotAllowedException("Cant mark task as DONE anonymously");
        }
        task.setStatus(TaskStatus.valueOf(newStatus));
        return mapToResponse(taskRepository.save(task));
    }


    @Override
    public void removeAssigment(Long projectId, Long taskId, Long userId) {
        Task task = taskRepository.findByIdAndProjectId(taskId, projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));


        if ("DONE".equalsIgnoreCase(String.valueOf(task.getStatus()))) {
            throw new TaskAssigmentNotAllowedException("Business rule violation: Task is DONE");
        }


        if (task.getAssigneduser() != null && task.getAssignedUserId().equals(userId)) {
            task.setAssigneduser(null);
            taskRepository.save(task);
        }
    }

private TaskResponseDTO mapToResponse(Task task) {
        TaskResponseDTO dto = new TaskResponseDTO();
        dto.setId(task.getId());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setPriority((task.getPriority()));
        dto.setStatus(task.getStatus());
        dto.setDueDate(task.getDueDate());
        dto.setCreatedAt(task.getCreatedAt());
        dto.setProjectId(task.getProject().getId());
        //Overdue converted code //
        if (task.getAssigneduser() != null) {
            dto.setAssignedUserId(task.getAssignedUserId());
            dto.setAssignedUsername(task.getAssigneduser().getUsername());
        } else {
            dto.setAssignedUserId(null);
            dto.setAssignedUsername(null);
        }
    if (task.getDueDate() != null && task.getDueDate().isBefore(LocalDate.now())) {
        dto.setOverdue(task.getDueDate().isBefore(LocalDate.now()) && "DONE".equalsIgnoreCase(String.valueOf(task.getStatus())));
    }
        return dto;





    }
}


