package com.taskflow.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class TaskRequest {

    @NotBlank(message = "Task title is required")
    @Size(min = 3, max = 100,
            message = "Title must be between 3 and 100 characters")
    private String title;

    @Size(max = 500,
            message = "Description cannot exceed 500 characters")
    private String description;

    @NotBlank(message = "Task status is required")
    @Pattern(
        regexp = "PENDING|IN_PROGRESS|COMPLETED",
        message = "Status must be PENDING, IN_PROGRESS or COMPLETED"
    )
    private String status;

    public TaskRequest() {
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
