package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    
    @GetMapping("/")
    public String home() {
        return "Hello, Spring Boot with Gradle! 🚀";
    }
    
    @GetMapping("/hello")
    public String hello() {
        return "Hello There from Spring Boot!";
    }
    
    @GetMapping("/api/status")
    public String status() {
        return "Application is running successfully!";
    }
}