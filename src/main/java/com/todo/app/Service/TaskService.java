package com.todo.app.Service;

import com.todo.app.Dto.TaskDto;
import com.todo.app.Entity.SuccessResponse;
import com.todo.app.Entity.Task;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;

import java.util.List;

public interface TaskService {
    SuccessResponse<Task> createTask(@Valid Task task);

    SuccessResponse<List<TaskDto>> getAll();

    SuccessResponse<TaskDto> getById(Long id);

    SuccessResponse<Task> update(Long id,@Valid Task task);

    SuccessResponse<Page<Task>> pageable(int page, int size);
}
