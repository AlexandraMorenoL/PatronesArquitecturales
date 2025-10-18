package com.example.secureapi.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.secureapi.model.Property;

public interface PropertyRepository extends JpaRepository<Property, Long> {}
