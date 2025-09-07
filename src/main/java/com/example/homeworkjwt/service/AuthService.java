package com.example.homeworkjwt.service;

import com.example.homeworkjwt.controller.request.LoginRequest;
import com.example.homeworkjwt.controller.request.RegisterRequest;
import com.example.homeworkjwt.controller.response.LoginResponse;
import com.example.homeworkjwt.controller.response.RegisterResponse;
import com.example.homeworkjwt.entity.UserEntity;
import org.springframework.http.ResponseEntity;

public interface AuthService {
    UserEntity findUserByUsername(String username);
    ResponseEntity<LoginResponse> login(LoginRequest body);
    ResponseEntity<RegisterResponse> register(RegisterRequest body);
}
