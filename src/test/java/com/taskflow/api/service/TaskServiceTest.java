
package com.taskflow.api.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import com.taskflow.api.dto.TaskRequest;
import com.taskflow.api.dto.TaskResponse;
import com.taskflow.api.entity.Task;
import com.taskflow.api.exception.TaskNotFoundException;
import com.taskflow.api.mapper.TaskMapper;
import com.taskflow.api.repository.TaskRepository;

import java.util.List;

class TaskServiceTest {

    private TaskRepository taskRepository;
    private TaskMapper taskMapper;
    private TaskService taskService;

    @BeforeEach
    void setUp() {
        taskRepository = mock(TaskRepository.class);
        taskMapper = mock(TaskMapper.class);

        taskService = new TaskService(taskRepository, taskMapper);
    }

    // Test 1: Get all tasks
    @Test
    void getAllTasks_shouldReturnTasks() {

        Task task = new Task("Learn Java", "Practice daily", "PENDING");
        TaskResponse response = new TaskResponse(
                1L, "Learn Java", "Practice daily", "PENDING");

        PageRequest pageable = PageRequest.of(0, 5);
        Page<Task> taskPage = new PageImpl<>(List.of(task));

        when(taskRepository.findAll(pageable)).thenReturn(taskPage);
        when(taskMapper.toResponse(task)).thenReturn(response);

        Page<TaskResponse> result = taskService.getAllTasks(pageable);

        assertEquals(1, result.getTotalElements());
        assertEquals("Learn Java", result.getContent().get(0).getTitle());

        verify(taskRepository).findAll(pageable);
    }

    // Test 2: Search and filter tasks
    @Test
    void searchAndFilterTasks_shouldReturnFilteredTasks() {

        Task task = new Task("Learn Spring", "Spring Boot practice", "PENDING");
        TaskResponse response = new TaskResponse(
                1L, "Learn Spring", "Spring Boot practice", "PENDING");

        PageRequest pageable = PageRequest.of(0, 5);
        Page<Task> taskPage = new PageImpl<>(List.of(task));

        when(taskRepository.searchAndFilter("Spring", "PENDING", pageable))
                .thenReturn(taskPage);

        when(taskMapper.toResponse(task)).thenReturn(response);

        Page<TaskResponse> result =
                taskService.searchAndFilterTasks("Spring", "PENDING", pageable);

        assertEquals(1, result.getTotalElements());
        assertEquals("Learn Spring", result.getContent().get(0).getTitle());

        verify(taskRepository).searchAndFilter("Spring", "PENDING", pageable);
    }

    // Test 3: Get task by ID
    @Test
    void getTaskById_shouldReturnTask() {

        Task task = new Task("Learn Java", "Practice daily", "PENDING");
        task.setId(1L);

        TaskResponse response = new TaskResponse(
                1L, "Learn Java", "Practice daily", "PENDING");

        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));
        when(taskMapper.toResponse(task)).thenReturn(response);

        TaskResponse result = taskService.getTaskById(1L);

        assertEquals(1L, result.getId());
        assertEquals("Learn Java", result.getTitle());
    }

    // Test 4: Get task by ID - Not Found
    @Test
    void getTaskById_shouldThrowExceptionWhenTaskNotFound() {

        when(taskRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(
                TaskNotFoundException.class,
                () -> taskService.getTaskById(99L)
        );
    }

    // Test 5: Create task
    @Test
    void createTask_shouldSaveAndReturnTask() {

        TaskRequest request = new TaskRequest();
        request.setTitle("Learn Java");
        request.setDescription("Practice daily");
        request.setStatus("PENDING");

        Task task = new Task("Learn Java", "Practice daily", "PENDING");
        Task savedTask = new Task("Learn Java", "Practice daily", "PENDING");
        savedTask.setId(1L);

        TaskResponse response = new TaskResponse(
                1L, "Learn Java", "Practice daily", "PENDING");

        when(taskMapper.toEntity(request)).thenReturn(task);
        when(taskRepository.save(task)).thenReturn(savedTask);
        when(taskMapper.toResponse(savedTask)).thenReturn(response);

        TaskResponse result = taskService.createTask(request);

        assertEquals(1L, result.getId());
        assertEquals("Learn Java", result.getTitle());

        verify(taskRepository).save(task);
    }

    // Test 6: Update task
    @Test
    void updateTask_shouldUpdateExistingTask() {

        Task existingTask = new Task(
                "Old Title", "Old Description", "PENDING");
        existingTask.setId(1L);

        TaskRequest request = new TaskRequest();
        request.setTitle("New Title");
        request.setDescription("New Description");
        request.setStatus("COMPLETED");

        TaskResponse response = new TaskResponse(
                1L, "New Title", "New Description", "COMPLETED");

        when(taskRepository.findById(1L))
                .thenReturn(Optional.of(existingTask));

        when(taskRepository.save(existingTask))
                .thenReturn(existingTask);

        when(taskMapper.toResponse(existingTask))
                .thenReturn(response);

        TaskResponse result = taskService.updateTask(1L, request);

        assertEquals("New Title", existingTask.getTitle());
        assertEquals("New Description", existingTask.getDescription());
        assertEquals("COMPLETED", existingTask.getStatus());

        assertEquals("New Title", result.getTitle());

        verify(taskRepository).save(existingTask);
    }

    // Test 7: Update task - Not Found
    @Test
    void updateTask_shouldThrowExceptionWhenTaskNotFound() {

        TaskRequest request = new TaskRequest();

        when(taskRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(
                TaskNotFoundException.class,
                () -> taskService.updateTask(99L, request)
        );

        verify(taskRepository, never()).save(any(Task.class));
    }

    // Test 8: Delete task
    @Test
    void deleteTask_shouldDeleteExistingTask() {

        Task task = new Task("Learn Java", "Practice daily", "PENDING");
        task.setId(1L);

        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));

        assertDoesNotThrow(() -> taskService.deleteTask(1L));

        verify(taskRepository).delete(task);
    }

    // Test 9: Delete task - Not Found
    @Test
    void deleteTask_shouldThrowExceptionWhenTaskNotFound() {

        when(taskRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(
                TaskNotFoundException.class,
                () -> taskService.deleteTask(99L)
        );

        verify(taskRepository, never()).delete(any(Task.class));
    }
}
