package com.example.Event_Management_System.config;


import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.Event_Management_System.entity.*;
import com.example.Event_Management_System.repository.*;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner createAdmin(UserRepository repository) {

        return args -> {

            if (!repository.existsByUsername("admin")) {

                User admin = new User();

                admin.setUsername("admin");
                admin.setEmail("admin@gmail.com");
                admin.setPassword("admin123");
                admin.setRole("ADMIN");

                repository.save(admin);
            }
        };
    }
}