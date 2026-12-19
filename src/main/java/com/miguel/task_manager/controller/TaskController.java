package com.miguel.task_manager.controller;

import com.miguel.task_manager.dtos.TaskCreateRequest;
import com.miguel.task_manager.dtos.TaskPatchRequest;
import com.miguel.task_manager.dtos.TaskReplaceRequest;
import com.miguel.task_manager.dtos.TaskResponse;
import com.miguel.task_manager.entity.Task;
import com.miguel.task_manager.mapper.TaskMapper;
import com.miguel.task_manager.repository.TaskRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {
    private final TaskRepository repository;
    private final TaskMapper mapper;

    @PostMapping
    public TaskResponse create(@Valid @RequestBody TaskCreateRequest createRequest) {
        return mapper.toResponse(
                        repository.save(
                                mapper.toEntity(createRequest)));
    }

    @GetMapping
    public List<TaskResponse> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> putById(@PathVariable Long id, @Valid @RequestBody TaskReplaceRequest replaceRequest)
    {
        return repository.findById(id)
                .map(task -> mapper.replaceEntity(replaceRequest, task))
                .map(repository::save)
                .map(mapper::toResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<TaskResponse> patchById(@PathVariable Long id, @Valid @RequestBody TaskPatchRequest patchRequest)
    {
        return repository.findById(id)
                .map(task -> mapper.patchEntity(patchRequest, task))
                .map(repository::save)
                .map(mapper::toResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id)
    {
        if (!repository.existsById(id))
            return ResponseEntity.notFound().build();

        repository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}