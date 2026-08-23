package com.learn.project_management_system.service;

import com.learn.project_management_system.model.Task;
import com.learn.project_management_system.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class TaskService {
    private TaskRepository taskRepository;


    @Autowired
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task addTask(Map<String, String> requestBody) {
        return taskRepository.save(new Task(requestBody.get("title")));
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Task getTask(Integer id) {
        return  taskRepository.findById(id).orElse(null);
    }


}
