package com.moviebookingsystem.security;

import com.moviebookingsystem.common.enums.UserRole;
import com.moviebookingsystem.exception.UnauthorizedException;
import com.moviebookingsystem.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.time.Instant;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Generates and validates RFC 7519 HS256 (HMAC-SHA256) JSON Web Tokens.
 */
@Component
@RequiredArgsConstructor
public class JwtTokenProvider {

    private static final String HMAC_ALGORITHM = "HmacSHA256";
    private static final Base64.Encoder URL_ENCODER = Base64.getUrlEncoder().withoutPadding();
    private static final Base64.Decoder URL_DECODER = Base64.getUrlDecoder();

    private final JwtProperties jwtProperties;
    private final TokenRevocationStore tokenRevocationStore;
    private final ObjectMapper objectMapper;

    public IssuedJwt generateToken(User user) {
        Instant now = Instant.now();
        Instant expiresAt = now.plusSeconds(jwtProperties.expirationSeconds());
        String tokenId = UUID.randomUUID().toString();

        Map<String, Object> header = new LinkedHashMap<>();
        header.put("alg", "HS256");
        header.put("typ", "JWT");

        Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("iss", jwtProperties.issuer());
        payload.put("sub", String.valueOf(user.getId()));
        payload.put("email", user.getEmail());
        payload.put("name", user.getFullName());
        payload.put("role", user.getRole().name());
        payload.put("jti", tokenId);
        payload.put("iat", now.getEpochSecond());
        payload.put("exp", expiresAt.getEpochSecond());

        String encodedHeader = encodeJson(header);
        String encodedPayload = encodeJson(payload);
        String signingInput = encodedHeader + "." + encodedPayload;
        String signature = sign(signingInput);

        JwtClaims claims = new JwtClaims(
                user.getId(),
                user.getEmail(),
                user.getFullName(),
                user.getRole(),
                tokenId,
                now,
                expiresAt
        );
        return new IssuedJwt(signingInput + "." + signature, claims);
    }

    public JwtClaims parseAndValidate(String token) {
        if (token == null || token.isBlank()) {
            throw new UnauthorizedException("JWT token is missing");
        }

        String[] parts = token.split("\\.");
        if (parts.length != 3) {
            throw new UnauthorizedException("Malformed JWT token");
        }

        Map<String, Object> header = decodeJson(parts[0]);
        if (!"HS256".equals(header.get("alg"))) {
            throw new UnauthorizedException("Unsupported JWT signing algorithm");
        }

        String signingInput = parts[0] + "." + parts[1];
        byte[] expectedSignature = signRaw(signingInput);
        byte[] actualSignature;
        try {
            actualSignature = URL_DECODER.decode(parts[2]);
        } catch (IllegalArgumentException ex) {
            throw new UnauthorizedException("Invalid JWT signature encoding");
        }

        if (!MessageDigest.isEqual(expectedSignature, actualSignature)) {
            throw new UnauthorizedException("Invalid JWT signature");
        }

        Map<String, Object> payload = decodeJson(parts[1]);
        String issuer = stringClaim(payload, "iss");
        if (!jwtProperties.issuer().equals(issuer)) {
            throw new UnauthorizedException("Invalid JWT issuer");
        }

        Instant expiresAt = Instant.ofEpochSecond(longClaim(payload, "exp"));
        if (!expiresAt.isAfter(Instant.now())) {
            throw new UnauthorizedException("JWT token has expired");
        }

        String tokenId = stringClaim(payload, "jti");
        if (tokenRevocationStore.isRevoked(tokenId)) {
            throw new UnauthorizedException("JWT token has been revoked");
        }

        Long userId;
        try {
            userId = Long.parseLong(stringClaim(payload, "sub"));
        } catch (NumberFormatException ex) {
            throw new UnauthorizedException("Invalid JWT subject claim");
        }

        UserRole role;
        try {
            role = UserRole.valueOf(stringClaim(payload, "role"));
        } catch (IllegalArgumentException ex) {
            throw new UnauthorizedException("Invalid JWT role claim");
        }

        Instant issuedAt = Instant.ofEpochSecond(longClaim(payload, "iat"));
        return new JwtClaims(
                userId,
                stringClaim(payload, "email"),
                stringClaim(payload, "name"),
                role,
                tokenId,
                issuedAt,
                expiresAt
        );
    }

    public long getExpirationSeconds() {
        return jwtProperties.expirationSeconds();
    }

    private String encodeJson(Map<String, Object> data) {
        try {
            byte[] jsonBytes = objectMapper.writeValueAsBytes(data);
            return URL_ENCODER.encodeToString(jsonBytes);
        } catch (Exception ex) {
            throw new IllegalStateException("Failed to serialize JWT segment", ex);
        }
    }

    private Map<String, Object> decodeJson(String encodedSegment) {
        try {
            byte[] decoded = URL_DECODER.decode(encodedSegment);
            return objectMapper.readValue(decoded, new TypeReference<>() {});
        } catch (Exception ex) {
            throw new UnauthorizedException("Malformed JWT payload");
        }
    }

    private String sign(String signingInput) {
        return URL_ENCODER.encodeToString(signRaw(signingInput));
    }

    private byte[] signRaw(String signingInput) {
        try {
            Mac mac = Mac.getInstance(HMAC_ALGORITHM);
            SecretKeySpec keySpec = new SecretKeySpec(
                    jwtProperties.secret().getBytes(StandardCharsets.UTF_8),
                    HMAC_ALGORITHM
            );
            mac.init(keySpec);
            return mac.doFinal(signingInput.getBytes(StandardCharsets.UTF_8));
        } catch (GeneralSecurityException ex) {
            throw new IllegalStateException("Failed to compute HMAC-SHA256 signature", ex);
        }
    }

    private String stringClaim(Map<String, Object> payload, String key) {
        Object value = payload.get(key);
        if (value == null || value.toString().isBlank()) {
            throw new UnauthorizedException("Missing required JWT claim: " + key);
        }
        return value.toString();
    }

    private long longClaim(Map<String, Object> payload, String key) {
        Object value = payload.get(key);
        if (value instanceof Number number) {
            return number.longValue();
        }
        if (value != null) {
            try {
                return Long.parseLong(value.toString());
            } catch (NumberFormatException ignored) {
                // fall through
            }
        }
        throw new UnauthorizedException("Invalid numeric JWT claim: " + key);
    }

    public record IssuedJwt(String token, JwtClaims claims) {
    }
}
