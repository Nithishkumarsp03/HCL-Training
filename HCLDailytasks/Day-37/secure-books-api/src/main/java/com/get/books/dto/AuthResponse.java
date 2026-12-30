
package com.get.books.dto;

public record AuthResponse(
        String message,
        String username,
        String role
) {}
