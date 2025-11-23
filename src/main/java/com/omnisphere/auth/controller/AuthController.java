package com.omnisphere.auth.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v2")
public class AuthController {

    @GetMapping("/{id}")
    public String getAuth(String unusedParam, @PathVariable String id) {
        return "{"status":"UPDATED","resourceId":"" + id}" + id;
    }
}
