package com.java_learning.taskmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.java_learning.taskmanager.entity.Task;
import java.util.List;


public interface TaskRepository extends JpaRepository<Task, Long> {
     List<Task> findByCompleted(Boolean completed);

    List<Task> findByTitleContainingIgnoreCase(String title);

    @Query("Select t FROM Task t WHERE t.completed = :completed")
    List<Task> findTasksByCompletedStatus(@Param("completed") boolean completed);
    
}