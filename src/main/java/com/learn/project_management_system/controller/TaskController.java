package com.learn.project_management_system.controller;

import com.learn.project_management_system.dto.CreateTaskRequest;
import com.learn.project_management_system.model.Task;
import com.learn.project_management_system.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RequestMapping("/api/v1/task")
@RestController
public class TaskController {
    private TaskService taskService;

    @Autowired
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/")
    public List<Task> getAllTasks(){
        return taskService.getAllTasks();
    }

    @PostMapping("/add")
    public Task addTask(@Valid @RequestBody CreateTaskRequest createTaskRequest){
        return taskService.addTask(createTaskRequest);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getTask(@PathVariable Integer id){
        return taskService.getTask(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateTask(@PathVariable Integer id, @RequestBody Map<String, String> updateRequest){
        return taskService.updateTask(id, updateRequest);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTask(@PathVariable Integer id){
        return taskService.deleteTask(id);
    }
}
