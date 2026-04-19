package com.yurii.pavlenko.taskmanager.repository;

import com.yurii.pavlenko.taskmanager.Task;
import java.util.List;

public interface TaskRepository {
    void add(Task task);
    List<Task> getAll();
}