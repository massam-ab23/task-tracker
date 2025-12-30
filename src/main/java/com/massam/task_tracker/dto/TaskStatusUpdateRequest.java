package com.massam.task_tracker.dto;

import com.massam.task_tracker.model.TaskStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

@Schema(name = "TaskStatusUpdateRequest", description = "Payload to update only the status of a task")
public class TaskStatusUpdateRequest {

    @Schema(description = "New status", example = "DONE", allowableValues = {"TODO", "DOING", "DONE"})
    @NotNull
    private TaskStatus status;

    public TaskStatus getStatus() { return status; }
    public void setStatus(TaskStatus status) { this.status = status; }
}
