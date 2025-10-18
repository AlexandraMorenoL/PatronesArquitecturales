package com.example.secureapi;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.secureapi.repo.UserRepository;
import com.example.secureapi.service.UserService;

@Configuration
public class InitData {
  @Bean
  CommandLineRunner seed(UserRepository repo, UserService users) {
    return args -> {
      if (repo.findByUsername("alice").isEmpty()) {
        users.createUser("alice", "password");
      }
    };
  }
}
