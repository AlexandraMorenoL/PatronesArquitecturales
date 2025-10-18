package com.example.secureapi.repo;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.secureapi.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
  Optional<User> findByUsername(String username);
}
