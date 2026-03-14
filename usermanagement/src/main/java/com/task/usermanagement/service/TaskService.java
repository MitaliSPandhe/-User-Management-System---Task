package com.task.usermanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.task.usermanagement.dao.UserManagementDAO;
import com.task.usermanagement.dao.UserTaskDAO;
import com.task.usermanagement.entity.Task;
import com.task.usermanagement.entity.User;

@Service
public class TaskService {

    @Autowired
    private UserTaskDAO taskDAO;

    @Autowired
    private UserManagementDAO userDAO;

    public Task assignTask(Long userId,Task task){

        User user=userDAO.getUserById(userId);

        task.setUser(user);

        return taskDAO.saveTask(task);
    }

    public List<Task> getTasksByUser(String email){
        return taskDAO.getTasksByUserEmail(email);
    }
}