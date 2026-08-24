package com.learn.project_management_system.taskflow;

import com.learn.project_management_system.ProjectManagementSystemApplication;
import com.learn.project_management_system.model.Task;
import com.learn.project_management_system.repository.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webtestclient.autoconfigure.AutoConfigureWebTestClient;
import org.springframework.test.web.reactive.server.WebTestClient;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        classes = ProjectManagementSystemApplication.class
)
@AutoConfigureWebTestClient
public class TaskControllerIntegrationTest {

    private WebTestClient webTestClient;
    private TaskRepository taskRepository;

    @Autowired
    public TaskControllerIntegrationTest(WebTestClient webTestClient, TaskRepository taskRepository) {
        this.webTestClient = webTestClient;
        this.taskRepository = taskRepository;
    }

    @BeforeEach
    public void emptyRepository(){
        taskRepository.deleteAll();
    }


    @Test
    void shouldAddTask(){
        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("title", "testing");

        Task responseBody = webTestClient.post()
                .uri("/api/v1/task/add")
                .bodyValue(requestBody)
                .exchange()
                .expectStatus().isOk()
                .expectBody(Task.class)
                .returnResult()
                .getResponseBody();

        assertThat(responseBody.getTitle()).isEqualTo(requestBody.get("title"));

        Task storedTask = taskRepository.findById(responseBody.getId()).orElse(null);

        assertThat(storedTask).isNotNull();
        assertThat(storedTask.getId()).isEqualTo(responseBody.getId());
        assertThat(storedTask.getTitle()).isEqualTo(responseBody.getTitle());
        assertThat(storedTask.getStatus()).isEqualTo(responseBody.getStatus());


    }

    @Test
    void shouldGetAllTasks(){
        String[] titleList = {"run", "walk", "sleep"};
        List<Task> storedTasks = new ArrayList<>();
        for(String title : titleList){
            storedTasks.add(taskRepository.save(new Task(title)));
        }

        List<Task> responseBody =  webTestClient.get()
                .uri("/api/v1/task/")
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(Task.class)
                .returnResult()
                .getResponseBody();

        Map<Integer, Task> retrievedTasks = new HashMap<>();
        for(Task task : responseBody){
            retrievedTasks.put(task.getId(), task);
        }

        for(Task storedTask : storedTasks){
            Task retrievedTask = retrievedTasks.get(storedTask.getId());
            assertThat(retrievedTask).isNotNull();
            assertThat(storedTask.getId()).isEqualTo(retrievedTask.getId());
            assertThat(storedTask.getTitle()).isEqualTo(retrievedTask.getTitle());
            assertThat(storedTask.getStatus()).isEqualTo(retrievedTask.getStatus());

        }
    }

    @Test
    void shouldGetTaskById(){
        Task storedTask = taskRepository.save(new Task("testing"));

        Task responseBody =  webTestClient.get()
                .uri(String.format("/api/v1/task/%d", storedTask.getId()))
                .exchange()
                .expectStatus().isOk()
                .expectBody(Task.class)
                .returnResult()
                .getResponseBody();

        assertThat(responseBody).isNotNull();
        assertThat(responseBody.getTitle()).isEqualTo(storedTask.getTitle());

        webTestClient.get()
                .uri(String.format("/api/v1/task/%d", storedTask.getId() + 1))
                .exchange()
                .expectStatus().isNotFound();


    }

    @Test
    void shouldUpdateTask(){
        Task storedTask = taskRepository.save(new Task("testing"));
        Map<String, String> updateRequest = Map.of("title", "integration testing", "status" , "completed");

        Task responseBody = webTestClient.put()
                .uri(String.format("/api/v1/task/%d", storedTask.getId()))
                .bodyValue(updateRequest)
                .exchange()
                .expectBody(Task.class)
                .returnResult()
                .getResponseBody();

        assertThat(responseBody.getId()).isEqualTo(storedTask.getId());
        assertThat(responseBody.getTitle()).isEqualTo(updateRequest.get("title"));
        assertThat(responseBody.getStatus()).isEqualTo(updateRequest.get("status"));

        webTestClient.put()
                .uri(String.format("/api/v1/task/%d", storedTask.getId() + 1))
                .bodyValue(updateRequest)
                .exchange()
                .expectStatus().isNotFound();
    }

    @Test
    void shouldDeleteTask(){
        Task storedTask = taskRepository.save(new Task("testing"));

        webTestClient.delete()
                .uri(String.format("/api/v1/task/%d",storedTask.getId() + 1))
                .exchange()
                .expectStatus().isNotFound();

        Task deletedtask = webTestClient.delete()
                .uri(String.format("/api/v1/task/%d",storedTask.getId()))
                .exchange()
                .expectBody(Task.class)
                .returnResult()
                .getResponseBody();

        assertThat(deletedtask.getTitle()).isEqualTo(storedTask.getTitle());
        assertThat(deletedtask.getStatus()).isEqualTo(storedTask.getStatus());

        Task task = taskRepository.findById(deletedtask.getId()).orElse(null);
        assertThat(task).isNull();


    }

}
