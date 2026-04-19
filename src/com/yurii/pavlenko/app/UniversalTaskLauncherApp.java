package com.yurii.pavlenko.app;

import com.yurii.pavlenko.taskmanager.repository.TaskRepository;
import com.yurii.pavlenko.taskmanager.repository.impl.InMemoryTaskRepository;
import com.yurii.pavlenko.taskmanager.service.TaskService;
import com.yurii.pavlenko.taskmanager.types.HomeTask;
import com.yurii.pavlenko.taskmanager.types.WorkTask;

public class UniversalTaskLauncherApp {
    public static void main(String[] args) {
        TaskRepository repository = new InMemoryTaskRepository();

        repository.add(new WorkTask("Prepare report", "Friday 6:00 PM"));
        repository.add(new HomeTask("Wash dishes", "kitchen"));

        TaskService service = new TaskService(repository);

        service.printAllTasksInfo();
        System.out.println();
        service.completeAllTasks();
    }
}