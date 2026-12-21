
package com.get.security.dto;

public record LoginResponse(
        String accessToken,
        String tokenType,
        long expiresIn
) {}
