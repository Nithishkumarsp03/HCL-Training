
package com.get.books.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.UUID;

@Service
public class JwtService {

    private final SecretKey key;

    public JwtService(@Value("${jwt.secret}") String secret) {
        this.key = Keys.hmacShaKeyFor(
                java.util.Base64.getDecoder().decode(secret));
    }

    public String generateToken(String username, String type, long duration) {
        long now = System.currentTimeMillis();

        return Jwts.builder()
                .subject(username)
                .id(UUID.randomUUID().toString())
                .claim("type", type)
                .issuedAt(new Date(now))
                .expiration(new Date(now + duration))
                .signWith(key)
                .compact();
    }

    public Jws<Claims> parse(String token) {
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token);
    }

    public String username(String token) {
        return parse(token).getPayload().getSubject();
    }

    public String tokenId(String token) {
        return parse(token).getPayload().getId();
    }

    public String tokenType(String token) {
        return parse(token).getPayload().get("type", String.class);
    }

    public boolean isValid(String token, String expectedType) {
        try {
            return expectedType.equals(tokenType(token));
        } catch (JwtException | IllegalArgumentException ex) {
            return false;
        }
    }

    public static final long ACCESS_EXPIRY = 5 * 60 * 1000L;
    public static final long REFRESH_EXPIRY = 7 * 24 * 60 * 60 * 1000L;
}
