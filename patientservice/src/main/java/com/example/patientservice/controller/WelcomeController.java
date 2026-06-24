package com.example.patientservice.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/welcome")
@RefreshScope  // ⭐ QUAN TRỌNG: Cho phép refresh biến
public class WelcomeController {

    // Lấy giá trị từ file cấu hình (key: app.welcome)
    @Value("${app.welcome}")
    private String welcomeMessage;

    @GetMapping
    public String getWelcomeMessage() {
        return welcomeMessage;
    }
}