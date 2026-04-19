package com.yurii.pavlenko.taskmanager.service;

import com.yurii.pavlenko.taskmanager.Task;
import com.yurii.pavlenko.taskmanager.repository.TaskRepository;

public class TaskService {
    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public void printAllTasksInfo() {
        for (Task task : repository.getAll()) {
            System.out.println(task.getInfo());
        }
    }

    public void completeAllTasks() {
        for (Task task : repository.getAll()) {
            task.complete();
        }
    }
}