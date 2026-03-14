package com.task.usermanagement.config;


import java.util.Set;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.task.usermanagement.dao.RoleRepository;
import com.task.usermanagement.dao.UserRepository;
import com.task.usermanagement.entity.Role;
import com.task.usermanagement.entity.User;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(UserRepository userRepository,
                               RoleRepository roleRepository,
                               PasswordEncoder passwordEncoder) {

        return args -> {

            Role adminRole = new Role();
            adminRole.setName("ADMIN");

            Role managerRole = new Role();
            managerRole.setName("MANAGER");

            Role userRole = new Role();
            userRole.setName("USER");

            roleRepository.save(adminRole);
            roleRepository.save(managerRole);
            roleRepository.save(userRole);

            User admin = new User();
            admin.setName("Admin");
            admin.setEmail("admin@gmail.com");
            admin.setPassword(passwordEncoder.encode("1234"));
            admin.setRoles(Set.of(adminRole));

            User manager = new User();
            manager.setName("Manager");
            manager.setEmail("manager@gmail.com");
            manager.setPassword(passwordEncoder.encode("1234"));
            manager.setRoles(Set.of(managerRole));

            User user = new User();
            user.setName("User");
            user.setEmail("user@gmail.com");
            user.setPassword(passwordEncoder.encode("1234"));
            user.setRoles(Set.of(userRole));

            userRepository.save(admin);
            userRepository.save(manager);
            userRepository.save(user);
        };
    }
}
