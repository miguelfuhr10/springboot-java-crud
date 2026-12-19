package com.miguel.task_manager.dtos;

import com.miguel.task_manager.entity.TaskPriority;
import com.miguel.task_manager.entity.TaskStatus;

import java.time.LocalDateTime;

public record TaskResponse(
        Long id,
        String title,
        String description,
        TaskPriority priority,
        TaskStatus status,
        LocalDateTime createdAt
) { }
