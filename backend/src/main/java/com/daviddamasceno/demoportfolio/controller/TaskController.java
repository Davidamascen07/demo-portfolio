package com.daviddamasceno.demoportfolio.controller;

import com.daviddamasceno.demoportfolio.model.Task;
import com.daviddamasceno.demoportfolio.model.User;
import com.daviddamasceno.demoportfolio.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping
    public ResponseEntity<Page<Task>> getAllTasks(
            @AuthenticationPrincipal User currentUser,
            Pageable pageable) {
        Page<Task> tasks = taskService.getTasksByUser(currentUser, pageable);
        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(
            @PathVariable Long id,
            @AuthenticationPrincipal User currentUser) {
        Task task = taskService.getTaskById(id, currentUser);
        return ResponseEntity.ok(task);
    }

    @PostMapping
    public ResponseEntity<Task> createTask(
            @Valid @RequestBody Task task,
            @AuthenticationPrincipal User currentUser) {
        task.setAssignedTo(currentUser);
        Task createdTask = taskService.createTask(task);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTask);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(
            @PathVariable Long id,
            @Valid @RequestBody Task taskDetails,
            @AuthenticationPrincipal User currentUser) {
        Task updatedTask = taskService.updateTask(id, taskDetails, currentUser);
        return ResponseEntity.ok(updatedTask);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(
            @PathVariable Long id,
            @AuthenticationPrincipal User currentUser) {
        taskService.deleteTask(id, currentUser);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<Page<Task>> searchTasks(
            @RequestParam String query,
            @AuthenticationPrincipal User currentUser,
            Pageable pageable) {
        Page<Task> tasks = taskService.searchTasks(currentUser, query, pageable);
        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Task>> getTasksByStatus(
            @PathVariable Task.Status status,
            @AuthenticationPrincipal User currentUser) {
        List<Task> tasks = taskService.getTasksByStatus(currentUser, status);
        return ResponseEntity.ok(tasks);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Task> updateTaskStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> statusUpdate,
            @AuthenticationPrincipal User currentUser) {
        Task.Status newStatus = Task.Status.valueOf(statusUpdate.get("status"));
        Task updatedTask = taskService.updateTaskStatus(id, newStatus, currentUser);
        return ResponseEntity.ok(updatedTask);
    }

    @GetMapping("/overdue")
    public ResponseEntity<List<Task>> getOverdueTasks(
            @AuthenticationPrincipal User currentUser) {
        List<Task> overdueTasks = taskService.getOverdueTasks(currentUser);
        return ResponseEntity.ok(overdueTasks);
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getTaskStats(
            @AuthenticationPrincipal User currentUser) {
        Map<String, Object> stats = taskService.getTaskStatistics(currentUser);
        return ResponseEntity.ok(stats);
    }
}
