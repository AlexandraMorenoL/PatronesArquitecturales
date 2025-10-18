package com.example.secureapi.web;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.example.secureapi.model.Property;
import com.example.secureapi.service.PropertyService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/properties")
@Validated
public class PropertyController {

  private final PropertyService service;

  public PropertyController(PropertyService service) { this.service = service; }

  @GetMapping
  public List<Property> all() { return service.findAll(); }

  @GetMapping("/{id}")
  public Property one(@PathVariable Long id) { return service.findById(id); }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public Property create(@Valid @RequestBody Property p) { return service.create(p); }

  @PutMapping("/{id}")
  public Property update(@PathVariable Long id, @Valid @RequestBody Property p) { return service.update(id, p); }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable Long id) { service.delete(id); }

  // Simple error mapping
  @ExceptionHandler(NoSuchElementException.class)
  @ResponseStatus(HttpStatus.NOT_FOUND)
  public Map<String,String> notFound(NoSuchElementException ex) {
    return Map.of("error", ex.getMessage());
  }
}
