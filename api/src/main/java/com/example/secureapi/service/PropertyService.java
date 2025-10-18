package com.example.secureapi.service;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.secureapi.model.Property;
import com.example.secureapi.repo.PropertyRepository;

@Service
@Transactional
public class PropertyService {
  private final PropertyRepository repo;

  public PropertyService(PropertyRepository repo) { this.repo = repo; }

  public List<Property> findAll() { return repo.findAll(); }

  public Property findById(Long id) {
    return repo.findById(id).orElseThrow(() -> new NoSuchElementException("Property " + id + " not found"));
  }

  public Property create(Property p) { return repo.save(p); }

  public Property update(Long id, Property p) {
    Property current = findById(id);
    current.setAddress(p.getAddress());
    current.setPrice(p.getPrice());
    current.setSize(p.getSize());
    current.setDescription(p.getDescription());
    return repo.save(current);
  }

  public void delete(Long id) {
    if (!repo.existsById(id)) throw new NoSuchElementException("Property " + id + " not found");
    repo.deleteById(id);
  }
}
