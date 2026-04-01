package com.example.vm_pilot_be.controller;

import com.example.vm_pilot_be.model.LoginRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {
  
  @PostMapping("/login")
  public String login(@RequestBody LoginRequest request) {
     if(request.getUsername().equals("test@test.com") && request.getPassword().equals("1234")) {
       return "Login successful!";
     } else {
       return "Invalid username or password.";
     }
  }
}
