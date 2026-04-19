package com.yurii.pavlenko.taskmanager.types;

import com.yurii.pavlenko.taskmanager.Task;

public class HomeTask extends Task {
    private String location;

    public HomeTask(String title, String location) {
        super(title);
        this.location = location;
    }

    @Override
    public void complete() {
        System.out.println("Task '" + title + "' completed.");
    }

    @Override
    public String getInfo() {
        return "Home Task: " + title + " [Location: " + location + "]";
    }
}