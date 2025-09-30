// package com.example.taskmanager.entity;

// import jakarta.persistence.*;
// import lombok.Data;

// @Entity
// @Data
// public class Task {
//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     private String title;
//     private String description;
//     private String status;  // e.g., "PENDING", "COMPLETED"

//     @ManyToOne
//     @JoinColumn(name = "user_id", referencedColumnName = "id")
//     private User user;

//     // Standard getters and setters
//     public Long getId() { return id; }
//     public void setId(Long id) { this.id = id; }
//     public String getTitle() { return title; }
//     public void setTitle(String title) { this.title = title; }
//     public String getDescription() { return description; }
//     public void setDescription(String description) { this.description = description; }
//     public String getStatus() { return status; }
//     public void setStatus(String status) { this.status = status; }
//     public User getUser() { return user; }
//     public void setUser(User user) { this.user = user; }
// }











package com.example.taskmanager.entity;

import com.fasterxml.jackson.annotation.JsonIgnore; // ADD THIS IMPORT
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private String status;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    @JsonIgnore // ADD THIS - FIXES CIRCULAR REFERENCE
    private User user;

    // Standard getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}