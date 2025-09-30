// package com.example.taskmanager.entity;

// import jakarta.persistence.*;
// import lombok.Data;
// import org.springframework.security.core.GrantedAuthority;
// import org.springframework.security.core.userdetails.UserDetails;

// import java.util.Collection;
// import java.util.List;

// @Entity
// @Table(name = "\"user\"")
// @Data
// public class User implements UserDetails {
//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     @Column(unique = true)
//     private String username;

//     private String password;  // Will be hashed

//     @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
//     private List<Task> tasks;

//     // Standard getters and setters
//     public Long getId() { return id; }
//     public void setId(Long id) { this.id = id; }
//     public String getUsername() { return username; }
//     public void setUsername(String username) { this.username = username; }
//     public String getPassword() { return password; }
//     public void setPassword(String password) { this.password = password; }
//     public List<Task> getTasks() { return tasks; }
//     public void setTasks(List<Task> tasks) { this.tasks = tasks; }

//     @Override
//     public Collection<? extends GrantedAuthority> getAuthorities() {
//         return List.of();  // No roles for simplicity
//     }

//     @Override
//     public boolean isAccountNonExpired() { return true; }
//     @Override
//     public boolean isAccountNonLocked() { return true; }
//     @Override
//     public boolean isCredentialsNonExpired() { return true; }
//     @Override
//     public boolean isEnabled() { return true; }
// }



package com.example.taskmanager.entity;

import com.fasterxml.jackson.annotation.JsonIgnore; // ADD THIS IMPORT
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "\"user\"")
@Data
public class User implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String username;

    private String password;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    @JsonIgnore // ADD THIS - FIXES LAZY LOADING
    private List<Task> tasks;

    // Standard getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public List<Task> getTasks() { return tasks; }
    public void setTasks(List<Task> tasks) { this.tasks = tasks; }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    @Override
    public boolean isAccountNonExpired() { return true; }
    @Override
    public boolean isAccountNonLocked() { return true; }
    @Override
    public boolean isCredentialsNonExpired() { return true; }
    @Override
    public boolean isEnabled() { return true; }
}