package com.spring.banking.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/public")
public class PublicController {

    @GetMapping("/info")
    public Map<String, String> getInfo() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "UP");
        response.put("message", "Banking System API is running. Please use /api/auth/register to get started.");
        return response;
    }
}
