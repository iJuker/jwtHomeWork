package com.example.homeworkjwt.configuration.jwt;

import com.example.homeworkjwt.configuration.exception.ResourceNotFoundException;
import com.example.homeworkjwt.util.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
@RequiredArgsConstructor
public class AuthFilter extends OncePerRequestFilter {
    private final JwtUtil jwtUtil;
    private static final AntPathMatcher MATCHER = new AntPathMatcher();
    private final String HEALTH_CHECK = "/health";
    private final String LOGIN = "/api/auth/login";
    private final String REGISTER = "/api/auth/register";
    private final List<String> EXCLUDED_PATHS = List.of(
            HEALTH_CHECK, LOGIN, REGISTER
    );

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        final var token = request.getHeader("Authorization");
        if (token == null || !token.startsWith("Bearer ")) {
            throw new ResourceNotFoundException("Unauthorized");
        }


        final String jwt = token.substring(7).trim();
        final boolean isValidToken = jwtUtil.validateToken(jwt);

        if(!isValidToken){
            throw new ResourceNotFoundException("Unauthorized");
        }

        filterChain.doFilter(request, response);
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        return EXCLUDED_PATHS.stream().anyMatch(pattern -> MATCHER.match(pattern, request.getRequestURI()));
    }
}
