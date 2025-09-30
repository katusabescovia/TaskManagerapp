// package com.example.taskmanager.service;

// import com.example.taskmanager.entity.Task;
// import com.example.taskmanager.repository.TaskRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.security.core.Authentication;
// import org.springframework.stereotype.Service;

// import java.util.List;

// @Service
// public class TaskService {
//     @Autowired
//     private TaskRepository taskRepository;

//     public Task create(Task task, Long userId) {
//         task.setUser(new com.example.taskmanager.entity.User());
//         task.getUser().setId(userId);
//         return taskRepository.save(task);
//     }

//     public List<Task> getAllForUser(Long userId) {
//         return taskRepository.findByUserId(userId);
//     }

//     public Task getById(Long id, Long userId) {
//         return taskRepository.findById(id)
//                 .filter(task -> task.getUser().getId().equals(userId))
//                 .orElseThrow(() -> new RuntimeException("Task not found or not owned"));
//     }

//     public Task update(Long id, Task updatedTask, Long userId) {
//         Task task = getById(id, userId);
//         task.setTitle(updatedTask.getTitle());
//         task.setDescription(updatedTask.getDescription());
//         task.setStatus(updatedTask.getStatus());
//         return taskRepository.save(task);
//     }

//     public void delete(Long id, Long userId) {
//         Task task = getById(id, userId);
//         taskRepository.delete(task);
//     }

//     public Long getUserId(Authentication authentication) {
//         User user = (User) authentication.getPrincipal();
//         return user.getId();
//     }
// }



package com.example.taskmanager.service;

import com.example.taskmanager.entity.Task;
import com.example.taskmanager.entity.User;  // Add this line
import com.example.taskmanager.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    @Autowired
    private TaskRepository taskRepository;

    public Task create(Task task, Long userId) {
        task.setUser(new User());
        task.getUser().setId(userId);
        return taskRepository.save(task);
    }

    public List<Task> getAllForUser(Long userId) {
        return taskRepository.findByUserId(userId);
    }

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