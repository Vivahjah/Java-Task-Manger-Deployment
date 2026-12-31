package com.java_learning.taskmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.java_learning.taskmanager.entity.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {

    
} 