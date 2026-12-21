
package com.get.security.controller;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/admin")
public class AdminController {

    @GetMapping("/dashboard")
    public Map<String, String> getDashboard() {
        return Map.of(
                "message", "Admin dashboard accessed successfully",
                "role", "ADMIN"
        );
    }
}
