package com.taskflow.taskflow_backend.service;

import com.taskflow.taskflow_backend.dto.TaskRequestDTO;
import com.taskflow.taskflow_backend.dto.TaskResponseDTO;
import com.taskflow.taskflow_backend.entity.Task;
import com.taskflow.taskflow_backend.exception.ResourceNotFoundException;
import com.taskflow.taskflow_backend.repository.TaskRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    // Constructor Injection (recommended)
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // CREATE
    public TaskResponseDTO createTask(TaskRequestDTO dto) {

        Task task = new Task();

        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setStatus(dto.getStatus());
        task.setDueDate(dto.getDueDate());

        Task savedTask = taskRepository.save(task);

        return mapToResponse(savedTask);
    }

    private TaskResponseDTO mapToResponse(Task task) {

        TaskResponseDTO dto = new TaskResponseDTO();

        dto.setId(task.getId());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setStatus(task.getStatus());
        dto.setDueDate(task.getDueDate());
        dto.setCreatedAt(task.getCreatedAt());

        return dto;
    }

    // READ ALL
    public List<TaskResponseDTO> getAllTasks() {
        return taskRepository.findAll().stream().map(this::mapToResponse).toList();
    }

    // READ BY ID
    public TaskResponseDTO getTaskById(Long id) {
        Task task = taskRepository.findById(id).orElse(null);

        if(task==null) {
            return null;
        }

        TaskResponseDTO responseDTO = new TaskResponseDTO();

        responseDTO.setId(task.getId());
        responseDTO.setTitle(task.getTitle());
        responseDTO.setDescription(task.getDescription());

        return responseDTO;

    }

    // UPDATE
    public TaskResponseDTO updateTask(Long id, Task updatedTask) throws ResourceNotFoundException {
        Task task = taskRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Task not found with id: " + id));

        if (task != null) {
            task.setTitle(updatedTask.getTitle());
            task.setDescription(updatedTask.getDescription());
            task.setDueDate(updatedTask.getDueDate());
            task.setStatus(updatedTask.getStatus());

            TaskResponseDTO responseDTO = new TaskResponseDTO();

            Task savedTask = taskRepository.save(task);

            responseDTO.setId(savedTask.getId());
            responseDTO.setTitle(savedTask.getTitle());
            responseDTO.setDescription(savedTask.getDescription());
            responseDTO.setDueDate(savedTask.getDueDate());
            responseDTO.setStatus(savedTask.getStatus());

            return responseDTO;
        }

        return null;
    }

    // DELETE
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    public List<TaskResponseDTO> getTasksByStatus(String status) {
        return taskRepository.findByStatus(status).stream().map(this::mapToResponse).toList();
    }

    public List<TaskResponseDTO> getTasksSortedByDueDate() {
        return taskRepository.findAll(Sort.by("dueDate").ascending()).stream().map(this::mapToResponse).toList();
    }
}