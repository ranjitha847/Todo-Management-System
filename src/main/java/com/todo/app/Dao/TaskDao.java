package com.todo.app.Dao;

import com.todo.app.Entity.Task;
import org.springframework.data.domain.Page;

public interface TaskDao {
    Page<Task> findTasksPaginated(int page, int size);
}
