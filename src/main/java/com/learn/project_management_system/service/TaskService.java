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


    public Task updateTask(Integer id, Map<String, String> updateRequest) {
        Task storedTask = taskRepository.findById(id).orElse(null);
        if(updateRequest.containsKey("title")){
            storedTask.setTitle(updateRequest.get("title"));
        }
        if(updateRequest.containsKey("status")){
            storedTask.setStatus(updateRequest.get("status"));
        }
        return taskRepository.save(storedTask);
    }

    public Task deleteTask(Integer id) {
        Task deletedtask = taskRepository.findById(id).orElse(null);
        taskRepository.deleteById(id);
        return deletedtask;
    }
}
