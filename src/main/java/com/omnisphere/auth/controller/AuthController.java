package com.omnisphere.auth.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v2")
public class AuthController {

    @GetMapping("/{id}")
    public String getAuth(@PathVariable String id) {
        return "{"broken":true,"id":"" + id + ""}";
    }
}
