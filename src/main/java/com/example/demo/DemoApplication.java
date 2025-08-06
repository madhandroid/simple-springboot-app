package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot Application class
 * This class bootstraps the entire Spring Boot application
 */
@SpringBootApplication
public class DemoApplication {

    /**
     * Main method to start the Spring Boot application
     * @param args command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
        System.out.println("Simple Spring Boot Application started successfully!");
    }
}