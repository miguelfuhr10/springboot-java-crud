package com.miguel.task_manager.mapper;

import com.miguel.task_manager.dtos.TaskCreateRequest;
import com.miguel.task_manager.dtos.TaskPatchRequest;
import com.miguel.task_manager.dtos.TaskReplaceRequest;
import com.miguel.task_manager.dtos.TaskResponse;
import com.miguel.task_manager.entity.Task;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper
{
    public Task toEntity(TaskCreateRequest createRequest)
    {
        Task task = new Task();

        task.setTitle(createRequest.title());
        task.setDescription(createRequest.description());

        if (createRequest.priority() != null)
            task.setPriority(createRequest.priority());

        if (createRequest.status() != null)
            task.setStatus(createRequest.status());

        return task;
    }

    public Task replaceEntity(TaskReplaceRequest replaceRequest, Task task)
    {
        task.setTitle(replaceRequest.title());
        task.setDescription(replaceRequest.description());
        task.setPriority(replaceRequest.priority());
        task.setStatus(replaceRequest.status());

        return task;
    }

    public Task patchEntity(TaskPatchRequest patchRequest, Task task)
    {
        if (patchRequest.title() != null)
            task.setTitle(patchRequest.title());

        if (patchRequest.description() != null)
            task.setDescription(patchRequest.description());

        if (patchRequest.priority() != null)
            task.setPriority(patchRequest.priority());

        if (patchRequest.status() != null)
            task.setStatus(patchRequest.status());

        return task;
    }

    public TaskResponse toResponse(Task task)
    {
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getPriority(),
                task.getStatus(),
                task.getCreatedAt()
        );
    }
}
