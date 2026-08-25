package com.learn.project_management_system.service;

import com.learn.project_management_system.dto.CreateTaskRequest;
import com.learn.project_management_system.model.Task;
import com.learn.project_management_system.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class TaskService {
    private TaskRepository taskRepository;


    @Autowired
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task addTask(CreateTaskRequest createTaskRequest) {
        return taskRepository.save(new Task(createTaskRequest.getTitle()));
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public ResponseEntity<?> getTask(Integer id) {
        Optional<Task> optional =  taskRepository.findById(id);
        if(optional.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(optional.get(), HttpStatus.OK);
    }


    public ResponseEntity<?> updateTask(Integer id, Map<String, String> updateRequest) {
        Optional<Task> optional = taskRepository.findById(id);
        if(optional.isEmpty()){
            return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        Task storedTask = optional.get();
        if(updateRequest.containsKey("title")){
            storedTask.setTitle(updateRequest.get("title"));
        }
        if(updateRequest.containsKey("status")){
            storedTask.setStatus(updateRequest.get("status"));
        }
        return new ResponseEntity<>(taskRepository.save(storedTask), HttpStatus.OK);
    }

    public ResponseEntity<?> deleteTask(Integer id) {
        Optional<Task> optional = taskRepository.findById(id);
        if(optional.isEmpty()){
            return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        Task deletedtask = optional.get();
        taskRepository.deleteById(id);
        return new ResponseEntity<>(deletedtask, HttpStatus.OK);
    }
}
