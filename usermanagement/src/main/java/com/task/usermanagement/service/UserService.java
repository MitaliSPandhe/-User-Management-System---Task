package com.task.usermanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.task.usermanagement.dao.RoleManagementDAO;
import com.task.usermanagement.dao.UserManagementDAO;
import com.task.usermanagement.entity.Role;
import com.task.usermanagement.entity.User;

@Service
public class UserService {

    @Autowired
    private UserManagementDAO userDAO;

    @Autowired
    private RoleManagementDAO roleDAO;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User createUser(User user){

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return userDAO.saveUser(user);
    }

    public List<User> getAllUsers(){
        return userDAO.getAllUsers();
    }

    public User updateUser(Long id,User updatedUser){

        User user=userDAO.getUserById(id);

        user.setName(updatedUser.getName());
        user.setEmail(updatedUser.getEmail());

        return userDAO.updateUser(user);
    }

    public void deleteUser(Long id){
        userDAO.deleteUser(id);
    }

    public User assignRole(Long userId,Long roleId){

        User user=userDAO.getUserById(userId);

        Role role=roleDAO.getRoleById(roleId);

        user.getRoles().add(role);

        return userDAO.updateUser(user);
    }

    public User getUserByEmail(String email){
        return userDAO.getUserByEmail(email);
    }
}