package com.example.service;

import jakarta.annotation.PostConstruct;
import java.util.logging.Logger;

public class SimpleService {
    
    private static final Logger logger = Logger.getLogger(SimpleService.class.getName());
    private String message;
    
    // Manual initialization instead of CDI @PostConstruct
    public void init() {
        message = "Hello from Simple Service!";
        logger.info("SimpleService initialized manually");
    }
    
    public String getMessage() {
        return message;
    }
    
    public String greet(String name) {
        return "Hello " + name + " from " + message;
    }
}