package com.taskflow.api.mapper;

import org.springframework.stereotype.Component;

import com.taskflow.api.dto.TaskRequest;
import com.taskflow.api.dto.TaskResponse;
import com.taskflow.api.entity.Task;

@Component
public class TaskMapper {

    // Convert TaskRequest DTO into Task Entity
    public Task toEntity(TaskRequest request) {

        Task task = new Task();

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus());

        return task;
    }

    // Convert Task Entity into TaskResponse DTO
    public TaskResponse toResponse(Task task) {

        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus()
        );
    }
}
