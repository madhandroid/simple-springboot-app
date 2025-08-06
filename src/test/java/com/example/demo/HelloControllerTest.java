package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.*;

/**
 * Unit tests for HelloController
 */
@WebMvcTest(HelloController.class)
public class HelloControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testHelloEndpoint() throws Exception {
        mockMvc.perform(get("/api/hello"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Hello, World!")));
    }

    @Test
    public void testHelloWithNameEndpoint() throws Exception {
        mockMvc.perform(get("/api/hello/John"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Hello, John!")));
    }

    @Test
    public void testHealthEndpoint() throws Exception {
        mockMvc.perform(get("/api/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status", is("UP")))
                .andExpect(jsonPath("$.application", is("simple-springboot-app")))
                .andExpect(jsonPath("$.version", is("1.0.0")));
    }

    @Test
    public void testInfoEndpoint() throws Exception {
        mockMvc.perform(get("/api/info"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.application", is("Simple Spring Boot Demo")))
                .andExpect(jsonPath("$.version", is("1.0.0")));
    }

    @Test
    public void testEchoEndpoint() throws Exception {
        String jsonRequest = "{\"message\":\"Hello World\"}";
        
        mockMvc.perform(post("/api/echo")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonRequest))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.original-message", is("Hello World")))
                .andExpect(jsonPath("$.echoed-message", is("Echo: Hello World")))
                .andExpect(jsonPath("$.length", is(11)));
    }

    @Test
    public void testCalculateEndpoint() throws Exception {
        mockMvc.perform(get("/api/calculate?a=10&b=5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.a", is(10)))
                .andExpect(jsonPath("$.b", is(5)))
                .andExpect(jsonPath("$.sum", is(15)))
                .andExpect(jsonPath("$.difference", is(5)))
                .andExpect(jsonPath("$.product", is(50)))
                .andExpect(jsonPath("$.division", is(2.0)));
    }

    @Test
    public void testCalculateWithZeroDivision() throws Exception {
        mockMvc.perform(get("/api/calculate?a=10&b=0"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.division", is("Cannot divide by zero")));
    }

    @Test
    public void testRootEndpoint() throws Exception {
        mockMvc.perform(get("/api/"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Welcome to Simple Spring Boot Application!")));
    }
}