package com.example.war_example.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
public class HealthCheckController {
    @GetMapping(value = "health_check")
    public ResponseEntity<Map<String, String>> healthCheck() throws Exception
    {
        return ResponseEntity.status(HttpStatus.OK).body(Collections.singletonMap("status", "OK"));
    }
}
