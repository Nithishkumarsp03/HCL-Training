package com.moviebookingsystem.service;

import com.moviebookingsystem.dto.AuthResponse;
import com.moviebookingsystem.dto.LoginRequest;
import com.moviebookingsystem.dto.RegisterRequest;
import com.moviebookingsystem.dto.UserProfileResponse;

/**
 * Service contract for user authentication and session token lifecycle.
 */
public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

    UserProfileResponse getCurrentUser(String authorizationHeader);

    void logout(String authorizationHeader);
}
