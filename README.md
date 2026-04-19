# Universal Task Manager: Advanced Polymorphism (JavaBasics_Task_343_V0.1)

## 📖 Description
A truly extensible system must handle specialized data without sacrificing architectural simplicity. This project evolves the Task Manager by introducing specialized task types: `WorkTask` (with deadlines) and `HomeTask` (with locations). Despite their different attributes, both are managed as a unified collection of `Task` objects. The `TaskService` and `TaskRepository` operate strictly on high-level abstractions, demonstrating how polymorphism allows a system to remain open for extension but closed for modification.

## 📋 Requirements Compliance
- **Specialized Abstraction**: Created distinct subclasses for Work and Home tasks with unique fields.
- **Unified Interface**: Used the `TaskRepository` interface to decouple storage from business logic.
- **Polymorphic Collection Management**: Proven that the service can iterate and process specialized tasks using only base-class methods.
- **Information Transparency**: Implemented descriptive methods to display unique task details while maintaining a common execution flow.

## 🚀 Architectural Stack
- Java 8+ (Abstract Classes, Interfaces, Polymorphism, Collections)

## 🏗️ Implementation Details
- **Task**: The base abstract class defining the common identity and contract.
- **WorkTask**: Specialized task for professional duties with a deadline.
- **HomeTask**: Specialized task for domestic chores with a location.
- **TaskService**: Manages polymorphic task operations (printing info, completing all).
- **InMemoryTaskRepository**: A concrete implementation of the storage interface.

## 📋 Expected result
```text
Work Task: Prepare report [Deadline: Friday 6:00 PM]
Home Task: Wash dishes [Location: kitchen]

Task 'Prepare report' completed.
Task 'Wash dishes' completed.
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_343/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── app/
    │                 │   └── UniversalTaskLauncherApp.java
    │                 └── taskmanager/
    │                     ├── repository/
    │                     │   ├── impl/
    │                     │   │   └── InMemoryTaskRepository.java
    │                     │   └── TaskRepository.java
    │                     ├── service/
    │                     │   └── TaskService.java
    │                     ├── types/
    │                     │   ├── WorkTask.java
    │                     │   └── HomeTask.java
    │                     └── Task.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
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
```
```java
package com.yurii.pavlenko.taskmanager;

public abstract class Task {
    protected String title;

    public Task(String title) {
        this.title = title;
    }

    public abstract void complete();
    public abstract String getInfo();
}
```
```java
package com.yurii.pavlenko.taskmanager.types;

import com.yurii.pavlenko.taskmanager.Task;

public class WorkTask extends Task {
    private String deadline;

    public WorkTask(String title, String deadline) {
        super(title);
        this.deadline = deadline;
    }

    @Override
    public void complete() {
        System.out.println("Task '" + title + "' completed.");
    }

    @Override
    public String getInfo() {
        return "Work Task: " + title + " [Deadline: " + deadline + "]";
    }
}
```
```java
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
```
## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
