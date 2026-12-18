package com.moviebookingsystem.service;

import com.moviebookingsystem.dto.AuthResponse;
import com.moviebookingsystem.dto.LoginRequest;
import com.moviebookingsystem.dto.RegisterRequest;
import com.moviebookingsystem.dto.UserProfileResponse;
import com.moviebookingsystem.security.JwtClaims;

/**
 * Service contract for user authentication and JWT lifecycle.
 */
public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

    UserProfileResponse getCurrentUser(Long userId);

    void logout(JwtClaims claims);
}
