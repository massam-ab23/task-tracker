package com.massam.task_tracker.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.massam.task_tracker.model.Priority;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

@Schema(name = "TaskCreateRequest", description = "Payload to create a new task")
public class TaskCreateRequest {

    @Schema(description = "Short task title", example = "Learn Spring Boot")
    @NotBlank
    @Size(max = 120)
    private String title;

    @Schema(description = "Optional longer description", example = "Build Task Tracker API with Swagger + tests")
    @Size(max = 2000)
    private String description;

    @Schema(description = "Task priority", example = "MEDIUM", allowableValues = {"LOW", "MEDIUM", "HIGH"})
    @NotNull
    private Priority priority;

    @Schema(description = "Optional due date (YYYY-MM-DD)", example = "2026-01-10", type = "string", format = "date")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate dueDate;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Priority getPriority() { return priority; }
    public void setPriority(Priority priority) { this.priority = priority; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
}
