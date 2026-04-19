package com.yurii.pavlenko.taskmanager.repository.impl;

import com.yurii.pavlenko.taskmanager.Task;
import com.yurii.pavlenko.taskmanager.repository.TaskRepository;
import java.util.ArrayList;
import java.util.List;

public class InMemoryTaskRepository implements TaskRepository {
    private final List<Task> tasks = new ArrayList<>();

    @Override
    public void add(Task task) {
        tasks.add(task);
    }

    @Override
    public List<Task> getAll() {
        return tasks;
    }
}