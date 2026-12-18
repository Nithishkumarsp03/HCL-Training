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
import com.moviebookingsystem.security.JwtClaims;
import com.moviebookingsystem.security.JwtTokenProvider;
import com.moviebookingsystem.security.PasswordHasher;
import com.moviebookingsystem.security.TokenRevocationStore;
import com.moviebookingsystem.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final AuthMapper authMapper;
    private final PasswordHasher passwordHasher;
    private final JwtTokenProvider jwtTokenProvider;
    private final TokenRevocationStore tokenRevocationStore;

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
    public UserProfileResponse getCurrentUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
        return authMapper.toProfileResponse(user);
    }

    @Override
    public void logout(JwtClaims claims) {
        tokenRevocationStore.revoke(claims.tokenId(), claims.expiresAt());
    }

    private AuthResponse issueTokenResponse(User user) {
        JwtTokenProvider.IssuedJwt issuedJwt = jwtTokenProvider.generateToken(user);
        return authMapper.toAuthResponse(user, issuedJwt, jwtTokenProvider.getExpirationSeconds());
    }
}
