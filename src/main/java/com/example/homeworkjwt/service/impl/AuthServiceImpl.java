package com.example.homeworkjwt.service.impl;

import com.example.homeworkjwt.configuration.exception.ResourceNotFoundException;
import com.example.homeworkjwt.controller.request.LoginRequest;
import com.example.homeworkjwt.controller.request.RegisterRequest;
import com.example.homeworkjwt.controller.response.LoginResponse;
import com.example.homeworkjwt.controller.response.RegisterResponse;
import com.example.homeworkjwt.entity.UserEntity;
import com.example.homeworkjwt.repository.UserRepository;
import com.example.homeworkjwt.service.AuthService;
import com.example.homeworkjwt.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Override
    public UserEntity findUserByUsername(String username) {
        UserEntity user = userRepository.findByUsername(username);
        if (user == null) {
            throw new ResourceNotFoundException("User not found");
        }
        return user;
    }

    @Override
    public ResponseEntity<RegisterResponse> register(RegisterRequest body) {
        final boolean isEmailExist = userRepository.existsByEmail(body.getEmail());
        final boolean isUsernameExist = userRepository.existsByUsername(body.getUsername());

        if (isEmailExist) {
            throw new ResourceNotFoundException("Email already exists!");
        }
        if (isUsernameExist) {
            throw new ResourceNotFoundException("Username already exists!");
        }

        // Encode password
        final String encodedPassword = passwordEncoder.encode(body.getPassword());
        UserEntity user = new UserEntity();
        user.setEmail(body.getEmail());
        user.setUsername(body.getUsername());
        user.setPassword(encodedPassword);
        user.setRole(body.getRole());
        userRepository.save(user);


        final UserEntity userDetails = this.findUserByUsername(body.getUsername());
        final String token = jwtUtil.generateToken(body.getUsername());


        final RegisterResponse registerResponse = new RegisterResponse(userDetails, token);
        return ResponseEntity.ok(registerResponse);
    }

    @Override
    public ResponseEntity<LoginResponse> login(LoginRequest body) {
        final UserEntity userDetails = this.findUserByUsername(body.getUsername());
        final String token = jwtUtil.generateToken(userDetails.getUsername());
        return ResponseEntity.ok(new LoginResponse(token));
    }


}
