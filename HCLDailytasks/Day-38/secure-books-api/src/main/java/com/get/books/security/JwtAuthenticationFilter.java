
package com.get.books.security;

import com.get.books.service.CustomUserDetailsService;
import com.get.books.service.JwtAuthService;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final JwtAuthService authService;
    private final CustomUserDetailsService userService;

    public JwtAuthenticationFilter(
            JwtService jwtService,
            JwtAuthService authService,
            CustomUserDetailsService userService) {
        this.jwtService = jwtService;
        this.authService = authService;
        this.userService = userService;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain chain) throws ServletException, IOException {

        String header = request.getHeader("Authorization");

        if (header != null && header.startsWith("Bearer ")) {
            String token = header.substring(7);

            try {
                if (!jwtService.isValid(token, "access") ||
                        authService.isAccessRevoked(
                                jwtService.tokenId(token))) {
                    response.sendError(401, "Invalid or revoked token");
                    return;
                }

                var user = userService.loadUserByUsername(
                        jwtService.username(token));

                var authentication =
                        new UsernamePasswordAuthenticationToken(
                                user, null, user.getAuthorities());

                authentication.setDetails(
                        new WebAuthenticationDetailsSource()
                                .buildDetails(request));

                SecurityContextHolder.getContext()
                        .setAuthentication(authentication);

            } catch (JwtException | IllegalArgumentException ex) {
                SecurityContextHolder.clearContext();
                response.sendError(401, "Invalid or expired JWT");
                return;
            }
        }

        chain.doFilter(request, response);
    }
}
