package com.java_learning.taskmanager.service;

import org.springframework.stereotype.Service;

import com.java_learning.taskmanager.repository.TaskRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List <Task> getAllTasks() {
        return 
    }
}
