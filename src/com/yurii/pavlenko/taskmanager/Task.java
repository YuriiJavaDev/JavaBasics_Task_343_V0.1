package com.yurii.pavlenko.taskmanager;

/**
 * Common foundation for all task types.
 */
public abstract class Task {
    protected String title;

    public Task(String title) {
        this.title = title;
    }

    public abstract void complete();
    public abstract String getInfo();
}