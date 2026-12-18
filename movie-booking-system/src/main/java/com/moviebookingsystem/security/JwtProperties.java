package com.moviebookingsystem.security;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Externalized JWT configuration bound from {@code app.jwt.*} properties.
 */
@ConfigurationProperties(prefix = "app.jwt")
public record JwtProperties(
        String secret,
        String issuer,
        long expirationSeconds
) {
    public JwtProperties {
        if (secret == null || secret.length() < 32) {
            throw new IllegalArgumentException("app.jwt.secret must be at least 32 characters");
        }
        if (issuer == null || issuer.isBlank()) {
            issuer = "movie-booking-system";
        }
        if (expirationSeconds <= 0) {
            expirationSeconds = 3600;
        }
    }
}
