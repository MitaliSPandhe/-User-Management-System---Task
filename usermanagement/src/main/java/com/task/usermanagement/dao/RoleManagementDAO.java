package com.task.usermanagement.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.task.usermanagement.entity.Role;

@Repository
public class RoleManagementDAO {

    @Autowired
    private RoleRepository roleRepository;

    public Role getRoleById(Long id){
        return roleRepository.findById(id).orElse(null);
    }
} 
