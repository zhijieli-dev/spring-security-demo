package com.example.repositories;

import com.example.entity.Task;
import com.example.entity.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByUser_Username(String username);
    Optional<Task> findByIdAndUser_Username(Long id, String username);
}
