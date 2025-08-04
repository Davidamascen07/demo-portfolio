package com.daviddamasceno.demoportfolio.repository;

import com.daviddamasceno.demoportfolio.model.Task;
import com.daviddamasceno.demoportfolio.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    
    Page<Task> findByAssignedTo(User user, Pageable pageable);
    
    List<Task> findByAssignedToAndStatus(User user, Task.Status status);
    
    @Query("SELECT t FROM Task t WHERE t.assignedTo = :user AND t.status = :status")
    List<Task> findTasksByUserAndStatus(@Param("user") User user, @Param("status") Task.Status status);
    
    @Query("SELECT t FROM Task t WHERE t.dueDate < :date AND t.status != 'COMPLETED'")
    List<Task> findOverdueTasks(@Param("date") LocalDateTime date);
    
    @Query("SELECT t FROM Task t WHERE t.assignedTo = :user AND " +
           "(LOWER(t.title) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(t.description) LIKE LOWER(CONCAT('%', :search, '%')))")
    Page<Task> searchTasksByUser(@Param("user") User user, @Param("search") String search, Pageable pageable);
    
    @Query("SELECT COUNT(t) FROM Task t WHERE t.assignedTo = :user AND t.status = :status")
    long countTasksByUserAndStatus(@Param("user") User user, @Param("status") Task.Status status);
    
    @Query("SELECT t FROM Task t WHERE t.assignedTo = :user AND t.priority = :priority")
    List<Task> findTasksByUserAndPriority(@Param("user") User user, @Param("priority") Task.Priority priority);
}
