package com.nax.skillswap_backend.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "${frontend.url}")
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "Skill Swap Backend is running successfully!";
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}
