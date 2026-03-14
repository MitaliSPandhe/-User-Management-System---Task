package com.task.usermanagement.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.task.usermanagement.entity.Task;

@Repository
public class UserTaskDAO {

    @Autowired
    private TaskRepository taskRepository;

    public Task saveTask(Task task){
        return taskRepository.save(task);
    }

    public List<Task> getTasksByUserEmail(String email){
        return taskRepository.findByUserEmail(email);
    }
}
