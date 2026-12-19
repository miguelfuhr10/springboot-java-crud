package com.miguel.task_manager.dtos;

import com.miguel.task_manager.entity.TaskPriority;
import com.miguel.task_manager.entity.TaskStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TaskReplaceRequest(
        @NotBlank
        @Size(max = 255)
        String title,
        String description,
        @NotNull
        TaskPriority priority,
        @NotNull
        TaskStatus status
) { }