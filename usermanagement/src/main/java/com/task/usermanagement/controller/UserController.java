package com.task.usermanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.task.usermanagement.entity.Task;
import com.task.usermanagement.entity.User;
import com.task.usermanagement.service.TaskService;
import com.task.usermanagement.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/user")
@PreAuthorize("hasRole('USER')")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private TaskService taskService;

    @GetMapping("/profile")
    public User getProfile(Authentication authentication){

        String email = authentication.getName();

        return userService.getUserByEmail(email);
    }

    @GetMapping("/tasks")
    public List<Task> getMyTasks(Authentication authentication){

        String email = authentication.getName();

        return taskService.getTasksByUser(email);
    }
    @PostMapping("/users")
    public ResponseEntity<User> createUser(@Valid @RequestBody User user){
        return ResponseEntity.ok(userService.createUser(user));
    }
}