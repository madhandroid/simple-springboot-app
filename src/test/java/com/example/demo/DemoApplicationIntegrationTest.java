package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpEntity;
import org.springframework.http.MediaType;

import java.util.Map;
import java.util.HashMap;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Integration tests for the Spring Boot application
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class DemoApplicationIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    private String createURLWithPort(String uri) {
        return "http://localhost:" + port + uri;
    }

    @Test
    public void contextLoads() {
        // Test that the application context loads successfully
    }

    @Test
    public void testHelloEndpointIntegration() {
        ResponseEntity<String> response = restTemplate.getForEntity(
                createURLWithPort("/api/hello"), String.class);
        
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).contains("Hello, World!");
    }

    @Test
    public void testHealthEndpointIntegration() {
        ResponseEntity<Map> response = restTemplate.getForEntity(
                createURLWithPort("/api/health"), Map.class);
        
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody().get("status")).isEqualTo("UP");
        assertThat(response.getBody().get("application")).isEqualTo("simple-springboot-app");
    }

    @Test
    public void testInfoEndpointIntegration() {
        ResponseEntity<Map> response = restTemplate.getForEntity(
                createURLWithPort("/api/info"), Map.class);
        
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody().get("application")).isEqualTo("Simple Spring Boot Demo");
        assertThat(response.getBody().get("version")).isEqualTo("1.0.0");
    }

    @Test
    public void testEchoEndpointIntegration() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        
        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("message", "Integration Test Message");
        
        HttpEntity<Map<String, String>> entity = new HttpEntity<>(requestBody, headers);
        
        ResponseEntity<Map> response = restTemplate.postForEntity(
                createURLWithPort("/api/echo"), entity, Map.class);
        
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody().get("original-message")).isEqualTo("Integration Test Message");
        assertThat(response.getBody().get("echoed-message")).isEqualTo("Echo: Integration Test Message");
    }

    @Test
    public void testCalculateEndpointIntegration() {
        ResponseEntity<Map> response = restTemplate.getForEntity(
                createURLWithPort("/api/calculate?a=20&b=4"), Map.class);
        
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody().get("sum")).isEqualTo(24);
        assertThat(response.getBody().get("product")).isEqualTo(80);
        assertThat(response.getBody().get("division")).isEqualTo(5.0);
    }

    @Test
    public void testPersonalizedGreeting() {
        ResponseEntity<String> response = restTemplate.getForEntity(
                createURLWithPort("/api/hello/IntegrationTest"), String.class);
        
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).contains("Hello, IntegrationTest!");
    }

    @Test
    public void testRootEndpointIntegration() {
        ResponseEntity<String> response = restTemplate.getForEntity(
                createURLWithPort("/api/"), String.class);
        
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).contains("Welcome to Simple Spring Boot Application!");
    }

    @Test
    public void testActuatorHealthEndpoint() {
        ResponseEntity<Map> response = restTemplate.getForEntity(
                createURLWithPort("/actuator/health"), Map.class);
        
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody().get("status")).isEqualTo("UP");
    }
}