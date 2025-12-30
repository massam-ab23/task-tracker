package com.massam.task_tracker.repository;

import com.massam.task_tracker.model.Priority;
import com.massam.task_tracker.model.Task;
import com.massam.task_tracker.model.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByStatus(TaskStatus status);

    List<Task> findByPriority(Priority priority);

    List<Task> findByStatusAndPriority(TaskStatus status, Priority priority);
}
