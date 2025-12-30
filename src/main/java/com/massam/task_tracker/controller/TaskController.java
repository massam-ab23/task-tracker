package com.massam.task_tracker.controller;

import com.massam.task_tracker.dto.TaskCreateRequest;
import com.massam.task_tracker.dto.TaskStatusUpdateRequest;
import com.massam.task_tracker.dto.TaskUpdateRequest;
import com.massam.task_tracker.model.Priority;
import com.massam.task_tracker.model.Task;
import com.massam.task_tracker.model.TaskStatus;
import com.massam.task_tracker.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.List;

@Tag(name = "Tasks", description = "Task management endpoints")
@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @Operation(summary = "List tasks", description = "Optionally filter by status and/or priority.")
    @GetMapping
    public List<Task> list(@RequestParam(required = false) TaskStatus status,
                           @RequestParam(required = false) Priority priority) {
        return service.list(status, priority);
    }

    @Operation(summary = "Get task by id")
    @GetMapping("/{id}")
    public Task get(@PathVariable Long id) {
        return service.get(id);
    }

    @Operation(summary = "Create a task")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Task create(@Valid @RequestBody TaskCreateRequest req) {
        return service.create(req);
    }

    @Operation(summary = "Update a task", description = "Replaces task fields (title, description, priority, status, dueDate).")
    @PutMapping("/{id}")
    public Task update(@PathVariable Long id, @Valid @RequestBody TaskUpdateRequest req) {
        return service.update(id, req);
    }

    @Operation(summary = "Update task status", description = "Updates only the task status (TODO/DOING/DONE).")
    @PatchMapping("/{id}/status")
    public Task updateStatus(@PathVariable Long id, @Valid @RequestBody TaskStatusUpdateRequest req) {
        return service.updateStatus(id, req.getStatus());
    }

    @Operation(summary = "Delete a task")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
