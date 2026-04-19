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