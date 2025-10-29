package com.TodoApp.TodoApp.Services;

import com.TodoApp.TodoApp.Repository.TaskRepository;
import com.TodoApp.TodoApp.models.Task;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class TaskServices {

    private final TaskRepository taskRepository;

    public TaskServices(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public void createTask(String title) {
        Task task = new Task();
        task.setTitle(title);
        task.setCompleted(false);
        taskRepository.save(task);
    }

    public void deleteTasks(Long id) {
        taskRepository.deleteById(id);
    }

    public void toggleTasks(Long id) throws Throwable {
        Task task = (Task) taskRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid Task id "));
        task.setCompleted(!task.isCompleted());
        taskRepository.save(task);

    }
}
