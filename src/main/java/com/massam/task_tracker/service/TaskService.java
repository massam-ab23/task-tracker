package com.massam.task_tracker.service;

import com.massam.task_tracker.dto.TaskCreateRequest;
import com.massam.task_tracker.dto.TaskUpdateRequest;
import com.massam.task_tracker.model.Priority;
import com.massam.task_tracker.model.Task;
import com.massam.task_tracker.model.TaskStatus;
import com.massam.task_tracker.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository repo;

    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }

    public List<Task> list(TaskStatus status, Priority priority) {
        if (status != null && priority != null) return repo.findByStatusAndPriority(status, priority);
        if (status != null) return repo.findByStatus(status);
        if (priority != null) return repo.findByPriority(priority);
        return repo.findAll();
    }

    public Task get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Task not found: " + id));
    }

    @Transactional
    public Task create(TaskCreateRequest req) {
        Task t = new Task();
        t.setTitle(req.getTitle());
        t.setDescription(req.getDescription());
        t.setPriority(req.getPriority());
        t.setDueDate(req.getDueDate());
        // status defaults to TODO
        return repo.save(t);
    }

    @Transactional
    public Task update(Long id, TaskUpdateRequest req) {
        Task t = get(id);
        t.setTitle(req.getTitle());
        t.setDescription(req.getDescription());
        t.setPriority(req.getPriority());
        t.setStatus(req.getStatus());
        t.setDueDate(req.getDueDate());
        return repo.save(t);
    }

    @Transactional
    public Task updateStatus(Long id, TaskStatus status) {
        Task t = get(id);
        t.setStatus(status);
        return repo.save(t);
    }

    @Transactional
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new NotFoundException("Task not found: " + id);
        repo.deleteById(id);
    }
}