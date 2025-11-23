package com.omnisphere.auth.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @GetMapping("/{id}")
    public String getAuth(@PathVariable String id) {
        return "auth-service data for ID: " + id;
    }
}
