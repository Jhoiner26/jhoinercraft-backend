package com.jhoinercraft.backend.repository;

import com.jhoinercraft.backend.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
