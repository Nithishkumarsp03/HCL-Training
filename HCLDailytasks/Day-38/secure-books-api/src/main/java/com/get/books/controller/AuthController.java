
package com.get.books.controller;

import com.get.books.dto.*;
import com.get.books.service.JwtAuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final JwtAuthService authService;

    public AuthController(JwtAuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<TokenResponse> login(
            @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/refresh")
    public ResponseEntity<TokenResponse> refresh(
            @RequestBody RefreshRequest request) {
        return ResponseEntity.ok(
                authService.refresh(request.refreshToken()));
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(
            @RequestHeader(value = "Authorization", required = false)
            String authorization,
            @RequestBody(required = false) RefreshRequest request) {

        authService.logout(
                authorization,
                request == null ? null : request.refreshToken());

        return ResponseEntity.noContent().build();
    }
}
