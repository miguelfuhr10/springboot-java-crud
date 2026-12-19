package com.miguel.task_manager.dtos;

import com.miguel.task_manager.entity.TaskPriority;
import com.miguel.task_manager.entity.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TaskCreateRequest(
        @NotBlank
        @Size(max = 255)
        String title,
        String description,
        TaskPriority priority,
        TaskStatus status
) { }