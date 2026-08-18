package com.learn.project_management_system.controller;

import com.learn.project_management_system.model.Task;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RequestMapping("/api/v1/task")
@RestController
public class TaskController {
    List<Task> taskList = new ArrayList<>();

    @GetMapping("/")
    public List<Task> getAllTasks(){
        return taskList;
    }

    @PostMapping("/add")
    public Task addTask(@RequestBody Map<String, String> requestBody){
        Task task = new Task(requestBody.get("title"));
        taskList.add(task);
        return task;
    }
}
