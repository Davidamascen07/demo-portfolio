package com.daviddamasceno.demoportfolio.graphql;

import com.daviddamasceno.demoportfolio.model.Task;
import com.daviddamasceno.demoportfolio.model.User;
import com.daviddamasceno.demoportfolio.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class TaskGraphQLController {

    @Autowired
    private TaskService taskService;

    @QueryMapping
    public List<Task> tasks(@AuthenticationPrincipal User currentUser) {
        return taskService.getAllTasksByUser(currentUser);
    }

    @QueryMapping
    public Task task(@Argument Long id, @AuthenticationPrincipal User currentUser) {
        return taskService.getTaskById(id, currentUser);
    }

    @QueryMapping
    public List<Task> tasksByStatus(@Argument String status, @AuthenticationPrincipal User currentUser) {
        Task.Status taskStatus = Task.Status.valueOf(status.toUpperCase());
        return taskService.getTasksByStatus(currentUser, taskStatus);
    }

    @MutationMapping
    public Task createTask(@Argument TaskInput input, @AuthenticationPrincipal User currentUser) {
        Task task = new Task();
        task.setTitle(input.getTitle());
        task.setDescription(input.getDescription());
        task.setPriority(Task.Priority.valueOf(input.getPriority().toUpperCase()));
        task.setAssignedTo(currentUser);
        
        return taskService.createTask(task);
    }

    @MutationMapping
    public Task updateTask(@Argument Long id, @Argument TaskInput input, @AuthenticationPrincipal User currentUser) {
        Task taskDetails = new Task();
        taskDetails.setTitle(input.getTitle());
        taskDetails.setDescription(input.getDescription());
        taskDetails.setPriority(Task.Priority.valueOf(input.getPriority().toUpperCase()));
        
        return taskService.updateTask(id, taskDetails, currentUser);
    }

    @MutationMapping
    public Boolean deleteTask(@Argument Long id, @AuthenticationPrincipal User currentUser) {
        taskService.deleteTask(id, currentUser);
        return true;
    }

    public static class TaskInput {
        private String title;
        private String description;
        private String priority;

        // Getters and Setters
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        
        public String getPriority() { return priority; }
        public void setPriority(String priority) { this.priority = priority; }
    }
}
