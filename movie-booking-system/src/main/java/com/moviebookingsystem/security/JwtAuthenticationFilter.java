package com.moviebookingsystem.security;

import com.moviebookingsystem.dto.ErrorResponse;
import com.moviebookingsystem.exception.UnauthorizedException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.time.LocalDateTime;

/**
 * Servlet middleware that intercepts incoming {@code /api/**} requests, validates Bearer JWTs
 * on protected routes, and attaches {@link JwtClaims} to the request context.
 */
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    public static final String AUTHENTICATED_USER_ATTR = "authenticatedUser";
    private static final String BEARER_PREFIX = "Bearer ";

    private final JwtTokenProvider jwtTokenProvider;
    private final ObjectMapper objectMapper;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {

        if (isPublicEndpoint(request)) {
            filterChain.doFilter(request, response);
            return;
        }

        String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);
        if (authHeader == null || !authHeader.startsWith(BEARER_PREFIX)) {
            writeUnauthorized(response, request.getRequestURI(),
                    "Missing or invalid Authorization header (expected 'Bearer <jwt>')");
            return;
        }

        String token = authHeader.substring(BEARER_PREFIX.length()).trim();
        try {
            JwtClaims claims = jwtTokenProvider.parseAndValidate(token);
            request.setAttribute(AUTHENTICATED_USER_ATTR, claims);
            filterChain.doFilter(request, response);
        } catch (UnauthorizedException ex) {
            writeUnauthorized(response, request.getRequestURI(), ex.getMessage());
        }
    }

    private boolean isPublicEndpoint(HttpServletRequest request) {
        if (HttpMethod.OPTIONS.matches(request.getMethod())) {
            return true;
        }

        String path = request.getRequestURI();
        if (!path.startsWith("/api/")) {
            // Allow Swagger UI, OpenAPI docs, and H2 console
            return true;
        }

        if (HttpMethod.POST.matches(request.getMethod())
                && ("/api/auth/login".equals(path) || "/api/auth/register".equals(path))) {
            return true;
        }

        if (HttpMethod.GET.matches(request.getMethod())
                && (path.startsWith("/api/movies")
                || path.startsWith("/api/theatres")
                || path.startsWith("/api/shows"))) {
            return true;
        }

        return false;
    }

    private void writeUnauthorized(HttpServletResponse response, String path, String message) throws IOException {
        ErrorResponse body = new ErrorResponse(
                LocalDateTime.now(),
                HttpStatus.UNAUTHORIZED.value(),
                HttpStatus.UNAUTHORIZED.getReasonPhrase(),
                message,
                path,
                null
        );
        response.setStatus(HttpStatus.UNAUTHORIZED.value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        objectMapper.writeValue(response.getWriter(), body);
    }
}
