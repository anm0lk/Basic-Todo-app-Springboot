package com.TodoApp.TodoApp.Repository;

import com.TodoApp.TodoApp.models.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository<Long> extends JpaRepository<Task,Long> {
}
