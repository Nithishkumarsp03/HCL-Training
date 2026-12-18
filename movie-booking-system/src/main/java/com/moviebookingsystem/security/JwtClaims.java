package com.moviebookingsystem.security;

import com.moviebookingsystem.common.enums.UserRole;

import java.time.Instant;

/**
 * Immutable representation of validated JWT claims attached to an authenticated request.
 */
public record JwtClaims(
        Long userId,
        String email,
        String fullName,
        UserRole role,
        String tokenId,
        Instant issuedAt,
        Instant expiresAt
) {
}
