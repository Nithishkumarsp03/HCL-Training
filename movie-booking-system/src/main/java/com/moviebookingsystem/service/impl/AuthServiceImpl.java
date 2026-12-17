package com.moviebookingsystem.service.impl;

import com.moviebookingsystem.dto.AuthResponse;
import com.moviebookingsystem.dto.LoginRequest;
import com.moviebookingsystem.dto.RegisterRequest;
import com.moviebookingsystem.dto.UserProfileResponse;
import com.moviebookingsystem.exception.ConflictException;
import com.moviebookingsystem.exception.ResourceNotFoundException;
import com.moviebookingsystem.exception.UnauthorizedException;
import com.moviebookingsystem.mapper.AuthMapper;
import com.moviebookingsystem.model.User;
import com.moviebookingsystem.repository.UserRepository;
import com.moviebookingsystem.security.PasswordHasher;
import com.moviebookingsystem.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final AuthMapper authMapper;
    private final PasswordHasher passwordHasher;
    private final Map<String, Long> activeTokens = new ConcurrentHashMap<>();

    @Override
    @Transactional
    public AuthResponse register(RegisterRequest request) {
        String normalizedEmail = request.email().trim().toLowerCase();
        if (userRepository.findByEmail(normalizedEmail).isPresent()) {
            throw new ConflictException("Email is already registered: " + normalizedEmail);
        }

        User user = authMapper.toEntity(request, normalizedEmail, passwordHasher.hash(request.password()));
        User saved = userRepository.save(user);
        return issueTokenResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest request) {
        String normalizedEmail = request.email().trim().toLowerCase();
        User user = userRepository.findByEmail(normalizedEmail)
                .orElseThrow(() -> new UnauthorizedException("Invalid email or password"));

        if (!passwordHasher.matches(request.password(), user.getPasswordHash())) {
            throw new UnauthorizedException("Invalid email or password");
        }

        return issueTokenResponse(user);
    }

    @Override
    @Transactional(readOnly = true)
    public UserProfileResponse getCurrentUser(String authorizationHeader) {
        String token = extractBearerToken(authorizationHeader);
        Long userId = activeTokens.get(token);
        if (userId == null) {
            throw new UnauthorizedException("Invalid or expired authentication token");
        }
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
        return authMapper.toProfileResponse(user);
    }

    @Override
    public void logout(String authorizationHeader) {
        String token = extractBearerToken(authorizationHeader);
        if (activeTokens.remove(token) == null) {
            throw new UnauthorizedException("Invalid or expired authentication token");
        }
    }

    private AuthResponse issueTokenResponse(User user) {
        String token = "mbs_" + UUID.randomUUID().toString().replace("-", "");
        activeTokens.put(token, user.getId());
        return authMapper.toAuthResponse(user, token);
    }

    private String extractBearerToken(String authorizationHeader) {
        if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
            throw new UnauthorizedException("Missing or invalid Authorization header (expected 'Bearer <token>')");
        }
        String token = authorizationHeader.substring(7).trim();
        if (token.isEmpty()) {
            throw new UnauthorizedException("Authentication token cannot be blank");
        }
        return token;
    }
}
