package com.moviebookingsystem.mapper;

import com.moviebookingsystem.common.enums.UserRole;
import com.moviebookingsystem.dto.AuthResponse;
import com.moviebookingsystem.dto.RegisterRequest;
import com.moviebookingsystem.dto.UserProfileResponse;
import com.moviebookingsystem.model.User;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * Maps between {@link User} entities and authentication/profile DTOs.
 */
@Component
public class AuthMapper {

    public User toEntity(RegisterRequest request, String normalizedEmail, String passwordHash) {
        return User.builder()
                .fullName(request.fullName().trim())
                .email(normalizedEmail)
                .passwordHash(passwordHash)
                .role(request.role() != null ? request.role() : UserRole.CUSTOMER)
                .build();
    }

    public AuthResponse toAuthResponse(User user, String token) {
        return new AuthResponse(
                token,
                "Bearer",
                user.getId(),
                user.getEmail(),
                user.getFullName(),
                user.getRole(),
                LocalDateTime.now()
        );
    }

    public UserProfileResponse toProfileResponse(User user) {
        return new UserProfileResponse(
                user.getId(),
                user.getEmail(),
                user.getFullName(),
                user.getRole(),
                user.getCreatedAt()
        );
    }
}
