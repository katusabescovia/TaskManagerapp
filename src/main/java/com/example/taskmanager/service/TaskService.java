



package com.example.taskmanager.service;

import com.example.taskmanager.entity.Task;
import com.example.taskmanager.entity.User;
import com.example.taskmanager.repository.TaskRepository;
import com.example.taskmanager.repository.UserRepository; 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; 

import java.util.List;

@Service
@Transactional // ADD THIS FOR TRANSACTION MANAGEMENT
public class TaskService {
    
    @Autowired
    private TaskRepository taskRepository;

    @Autowired 
    private UserRepository userRepository;

    public Task create(Task task, Long userId) {
        // FIX: Get real user from database, not create empty one
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        task.setUser(user);
        return taskRepository.save(task);
    }

    @Transactional(readOnly = true) 
    public List<Task> getAllForUser(Long userId) {
        return taskRepository.findByUserId(userId);
    }

    @Transactional(readOnly = true) 
    public Task getById(Long id, Long userId) {
        return taskRepository.findById(id)
                .filter(task -> task.getUser().getId().equals(userId))
                .orElseThrow(() -> new RuntimeException("Task not found or not owned"));
    }

    public Task update(Long id, Task updatedTask, Long userId) {
        Task task = getById(id, userId);
        task.setTitle(updatedTask.getTitle());
        task.setDescription(updatedTask.getDescription());
        task.setStatus(updatedTask.getStatus());
        return taskRepository.save(task);
    }

    public void delete(Long id, Long userId) {
        Task task = getById(id, userId);
        taskRepository.delete(task);
    }

    public Long getUserId(Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        return user.getId();
    }
}