package com.java_learning.taskmanager.service;

import java.util.List;


import org.springframework.stereotype.Service;

import com.java_learning.taskmanager.entity.Task;
import com.java_learning.taskmanager.exception.TaskNotFoundException;
import com.java_learning.taskmanager.repository.TaskRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
    }

    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    public Task updateTask(Long id, Task updatedTask) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));

        task.setTitle(updatedTask.getTitle());
        task.setDescription(updatedTask.getDescription());
        task.setCompleted(updatedTask.getCompleted());
        return taskRepository.save(task);
    }

    

    public boolean deleteTask(Long id) {

    Task task = taskRepository.findById(id)
            .orElseThrow(() -> new TaskNotFoundException(id));

    taskRepository.delete(task);

    return true;
}

    public List<Task> getCompletedTasks(boolean status) {
        return taskRepository.findByCompleted(status);
    }

    public List<Task> searchTaskByTitle(String title) {
        return taskRepository.findByTitleContainingIgnoreCase(title);
    }
}
