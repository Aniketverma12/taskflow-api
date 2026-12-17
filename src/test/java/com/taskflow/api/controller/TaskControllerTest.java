package com.taskflow.api.controller;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;
import org.springframework.data.web.PageableHandlerMethodArgumentResolver;

import com.taskflow.api.dto.TaskRequest;
import com.taskflow.api.dto.TaskResponse;
import com.taskflow.api.service.TaskService;

class TaskControllerTest {

    private MockMvc mockMvc;
    private TaskService taskService;
    private LocalValidatorFactoryBean validator;

    @BeforeEach
    void setUp() {

        taskService = mock(TaskService.class);

        TaskController controller = new TaskController(taskService);

        validator = new LocalValidatorFactoryBean();
        validator.afterPropertiesSet();

        mockMvc = MockMvcBuilders.standaloneSetup(controller)
                .setValidator(validator)
                .setCustomArgumentResolvers(
                        new PageableHandlerMethodArgumentResolver())
                .build();
    }

    // Helper method for creating a paginated response
    private Page<TaskResponse> createPage(TaskResponse response) {

        return new PageImpl<>(
                List.of(response),
                PageRequest.of(0, 5),
                1
        );
    }

    // Test 1: Get all tasks
    @Test
    void getAllTasks_shouldReturn200() throws Exception {

        TaskResponse response = new TaskResponse(
                1L, "Learn Java", "Practice Java", "PENDING");

        when(taskService.getAllTasks(any()))
                .thenReturn(createPage(response));

        mockMvc.perform(get("/api/v1/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].title")
                        .value("Learn Java"));

        verify(taskService).getAllTasks(any());
    }

    // Test 2: Search and filter tasks
    @Test
    void searchTasks_shouldReturn200() throws Exception {

        TaskResponse response = new TaskResponse(
                1L, "Learn Spring", "Spring Boot", "PENDING");

        when(taskService.searchAndFilterTasks(
                eq("Spring"), eq("PENDING"), any()))
                .thenReturn(createPage(response));

        mockMvc.perform(get("/api/v1/tasks/search")
                        .param("title", "Spring")
                        .param("status", "PENDING"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].title")
                        .value("Learn Spring"));

        verify(taskService).searchAndFilterTasks(
                eq("Spring"), eq("PENDING"), any());
    }

    // Test 3: Get task by ID
    @Test
    void getTaskById_shouldReturn200() throws Exception {

        TaskResponse response = new TaskResponse(
                1L, "Learn Java", "Practice Java", "PENDING");

        when(taskService.getTaskById(1L))
                .thenReturn(response);

        mockMvc.perform(get("/api/v1/tasks/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Learn Java"));
    }

    // Test 4: Create task
    @Test
    void createTask_shouldReturn201() throws Exception {

        TaskResponse response = new TaskResponse(
                1L, "Learn Java", "Practice Java", "PENDING");

        when(taskService.createTask(any(TaskRequest.class)))
                .thenReturn(response);

        mockMvc.perform(post("/api/v1/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "title": "Learn Java",
                                    "description": "Practice Java",
                                    "status": "PENDING"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Learn Java"));
    }

    // Test 5: Update task
    @Test
    void updateTask_shouldReturn200() throws Exception {

        TaskResponse response = new TaskResponse(
                1L, "Updated Java", "Advanced Java", "COMPLETED");

        when(taskService.updateTask(eq(1L), any(TaskRequest.class)))
                .thenReturn(response);

        mockMvc.perform(put("/api/v1/tasks/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "title": "Updated Java",
                                    "description": "Advanced Java",
                                    "status": "COMPLETED"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Updated Java"));
    }

    // Test 6: Delete task
    @Test
    void deleteTask_shouldReturn204() throws Exception {

        doNothing().when(taskService).deleteTask(1L);

        mockMvc.perform(delete("/api/v1/tasks/1"))
                .andExpect(status().isNoContent());

        verify(taskService).deleteTask(1L);
    }

    // Test 7: Invalid request validation
    @Test
    void createTaskWithInvalidData_shouldReturn400() throws Exception {

        mockMvc.perform(post("/api/v1/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "title": "",
                                    "description": "Test",
                                    "status": "INVALID"
                                }
                                """))
                .andExpect(status().isBadRequest());

        verify(taskService, never())
                .createTask(any(TaskRequest.class));
    }
}