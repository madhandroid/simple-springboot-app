package com.example.demo;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * REST Controller providing various endpoints for testing
 */
@RestController
@RequestMapping("/api")
public class HelloController {

    /**
     * Simple hello endpoint
     * @return greeting message
     */
    @GetMapping("/hello")
    public String hello() {
        return "Hello, World! Spring Boot application is running successfully.";
    }

    /**
     * Personalized greeting endpoint
     * @param name the name to greet
     * @return personalized greeting
     */
    @GetMapping("/hello/{name}")
    public String helloName(@PathVariable String name) {
        return String.format("Hello, %s! Welcome to our Spring Boot application.", name);
    }

    /**
     * Health check endpoint
     * @return application status
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> status = new HashMap<>();
        status.put("status", "UP");
        status.put("timestamp", LocalDateTime.now());
        status.put("application", "simple-springboot-app");
        status.put("version", "1.0.0");
        return ResponseEntity.ok(status);
    }

    /**
     * Info endpoint
     * @return application information
     */
    @GetMapping("/info")
    public Map<String, Object> info() {
        Map<String, Object> info = new HashMap<>();
        info.put("application", "Simple Spring Boot Demo");
        info.put("version", "1.0.0");
        info.put("description", "Demo project for Spring Boot testing with CI/CD pipeline");
        info.put("java-version", System.getProperty("java.version"));
        info.put("timestamp", LocalDateTime.now());
        return info;
    }

    /**
     * Echo endpoint for testing POST requests
     * @param message the message to echo
     * @return echoed message with metadata
     */
    @PostMapping("/echo")
    public Map<String, Object> echo(@RequestBody Map<String, String> request) {
        Map<String, Object> response = new HashMap<>();
        response.put("original-message", request.get("message"));
        response.put("echoed-message", "Echo: " + request.get("message"));
        response.put("timestamp", LocalDateTime.now());
        response.put("length", request.get("message") != null ? request.get("message").length() : 0);
        return response;
    }

    /**
     * Simple calculation endpoint for testing
     * @param a first number
     * @param b second number
     * @return calculation results
     */
    @GetMapping("/calculate")
    public Map<String, Object> calculate(@RequestParam int a, @RequestParam int b) {
        Map<String, Object> result = new HashMap<>();
        result.put("a", a);
        result.put("b", b);
        result.put("sum", a + b);
        result.put("difference", a - b);
        result.put("product", a * b);
        if (b != 0) {
            result.put("division", (double) a / b);
        } else {
            result.put("division", "Cannot divide by zero");
        }
        result.put("timestamp", LocalDateTime.now());
        return result;
    }

    /**
     * Root endpoint
     * @return welcome message
     */
    @GetMapping("/")
    public String root() {
        return "Welcome to Simple Spring Boot Application! Try /api/hello, /api/health, or /api/info";
    }
}