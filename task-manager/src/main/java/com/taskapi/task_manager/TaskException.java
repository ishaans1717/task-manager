package com.taskapi.task_manager;

public class TaskException extends RuntimeException{
    public TaskException(Long id) {
        super("Task not found with id: " + id);
    }
}
