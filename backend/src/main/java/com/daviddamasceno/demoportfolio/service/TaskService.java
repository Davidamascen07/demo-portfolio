package com.daviddamasceno.demoportfolio.service;

import com.daviddamasceno.demoportfolio.model.Task;
import com.daviddamasceno.demoportfolio.model.User;
import com.daviddamasceno.demoportfolio.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    public Page<Task> getTasksByUser(User user, Pageable pageable) {
        return taskRepository.findByAssignedTo(user, pageable);
    }

    public List<Task> getAllTasksByUser(User user) {
        return taskRepository.findByAssignedTo(user, Pageable.unpaged()).getContent();
    }

    public Task getTaskById(Long id, User user) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task não encontrada"));
        
        if (!task.getAssignedTo().getId().equals(user.getId())) {
            throw new RuntimeException("Acesso negado à task");
        }
        
        return task;
    }

    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    public Task updateTask(Long id, Task taskDetails, User user) {
        Task existingTask = getTaskById(id, user);
        
        existingTask.setTitle(taskDetails.getTitle());
        existingTask.setDescription(taskDetails.getDescription());
        existingTask.setPriority(taskDetails.getPriority());
        existingTask.setDueDate(taskDetails.getDueDate());
        
        if (taskDetails.getStatus() != null) {
            existingTask.setStatus(taskDetails.getStatus());
        }
        
        return taskRepository.save(existingTask);
    }

    public Task updateTaskStatus(Long id, Task.Status status, User user) {
        Task task = getTaskById(id, user);
        task.setStatus(status);
        return taskRepository.save(task);
    }

    public void deleteTask(Long id, User user) {
        Task task = getTaskById(id, user);
        taskRepository.delete(task);
    }

    public Page<Task> searchTasks(User user, String query, Pageable pageable) {
        return taskRepository.searchTasksByUser(user, query, pageable);
    }

    public List<Task> getTasksByStatus(User user, Task.Status status) {
        return taskRepository.findByAssignedToAndStatus(user, status);
    }

    public List<Task> getOverdueTasks(User user) {
        List<Task> allOverdue = taskRepository.findOverdueTasks(LocalDateTime.now());
        return allOverdue.stream()
                .filter(task -> task.getAssignedTo().getId().equals(user.getId()))
                .toList();
    }

    public Map<String, Object> getTaskStatistics(User user) {
        Map<String, Object> stats = new HashMap<>();
        
        stats.put("total", taskRepository.findByAssignedTo(user, Pageable.unpaged()).getTotalElements());
        stats.put("pending", taskRepository.countTasksByUserAndStatus(user, Task.Status.PENDING));
        stats.put("inProgress", taskRepository.countTasksByUserAndStatus(user, Task.Status.IN_PROGRESS));
        stats.put("completed", taskRepository.countTasksByUserAndStatus(user, Task.Status.COMPLETED));
        stats.put("cancelled", taskRepository.countTasksByUserAndStatus(user, Task.Status.CANCELLED));
        
        List<Task> overdueTasks = getOverdueTasks(user);
        stats.put("overdue", overdueTasks.size());
        
        return stats;
    }
}
