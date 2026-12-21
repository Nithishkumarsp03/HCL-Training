
package com.get.security.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/student")
public class StudentController {

    @GetMapping("/profile")
    public Map<String, String> getProfile(Authentication authentication) {

        return Map.of(
                "message", "Student profile accessed successfully",
                "username", authentication.getName(),
                "role", "STUDENT"
        );
    }
}
