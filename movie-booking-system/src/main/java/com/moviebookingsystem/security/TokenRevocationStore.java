package com.moviebookingsystem.security;

import java.time.Instant;

/**
 * Store for revoked JWT IDs ({@code jti}) so logged-out tokens cannot be reused before expiry.
 */
public interface TokenRevocationStore {

    void revoke(String tokenId, Instant expiresAt);

    boolean isRevoked(String tokenId);
}
