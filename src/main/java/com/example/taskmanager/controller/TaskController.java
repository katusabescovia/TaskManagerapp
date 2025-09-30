// package com.example.taskmanager.controller;

// import com.example.taskmanager.entity.Task;
// import com.example.taskmanager.service.TaskService;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.security.core.Authentication;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.bind.annotation.CrossOrigin;
// import java.util.List;
// @CrossOrigin(origins = "http://localhost:4200")
// @RestController
// @RequestMapping("/api/tasks")
// public class TaskController {
//     @Autowired
//     private TaskService taskService;

//     @PostMapping
//     public Task create(@RequestBody Task task, Authentication authentication) {
//         Long userId = taskService.getUserId(authentication);
//         return taskService.create(task, userId);
//     }

//     @GetMapping
//     public List<Task> getAll(Authentication authentication) {
//         Long userId = taskService.getUserId(authentication);
//         return taskService.getAllForUser(userId);
//     }

//     @GetMapping("/{id}")
//     public Task getById(@PathVariable Long id, Authentication authentication) {
//         Long userId = taskService.getUserId(authentication);
//         return taskService.getById(id, userId);
//     }

//     @PutMapping("/{id}")
//     public Task update(@PathVariable Long id, @RequestBody Task task, Authentication authentication) {
//         Long userId = taskService.getUserId(authentication);
//         return taskService.update(id, task, userId);
//     }

//     @DeleteMapping("/{id}")
//     public ResponseEntity<?> delete(@PathVariable Long id, Authentication authentication) {
//         Long userId = taskService.getUserId(authentication);
//         taskService.delete(id, userId);
//         return ResponseEntity.ok().build();
//     }
// }












package com.example.taskmanager.controller;

import com.example.taskmanager.entity.Task;
import com.example.taskmanager.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;
import java.util.List;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    @Autowired
    private TaskService taskService;

    @PostMapping
    public Task create(@RequestBody Task task, Authentication authentication) {
        Long userId = taskService.getUserId(authentication);
        return taskService.create(task, userId);
    }

    @GetMapping
    public List<Task> getAll(Authentication authentication) {
        Long userId = taskService.getUserId(authentication);
        return taskService.getAllForUser(userId);
    }

    @GetMapping("/{id}")
    public Task getById(@PathVariable Long id, Authentication authentication) {
        Long userId = taskService.getUserId(authentication);
        return taskService.getById(id, userId);
    }

    @PutMapping("/{id}")
    public Task update(@PathVariable Long id, @RequestBody Task task, Authentication authentication) {
        Long userId = taskService.getUserId(authentication);
        return taskService.update(id, task, userId);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id, Authentication authentication) {
        Long userId = taskService.getUserId(authentication);
        taskService.delete(id, userId);
        return ResponseEntity.ok().build();
    }
}