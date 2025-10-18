package com.example.secureapi.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.secureapi.model.User;
import com.example.secureapi.repo.UserRepository;

@Service
public class UserService {

  private final UserRepository repo;
  private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

  public UserService(UserRepository repo) {
    this.repo = repo;
  }

  public User createUser(String username, String rawPassword) {
    String hash = encoder.encode(rawPassword);
    return repo.save(new User(username, hash));
  }
}
