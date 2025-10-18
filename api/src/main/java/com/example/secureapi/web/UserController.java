package com.example.secureapi.web;

import java.security.Principal;
import java.util.Map;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class UserController {

  @GetMapping("/health")
  public Map<String,Object> health() {
    return Map.of("status","ok");
  }

  @GetMapping("/me")
  public Map<String,Object> me(Principal principal) {
    return Map.of("user", principal.getName(), "roles", new String[]{"USER"});
  }
}
