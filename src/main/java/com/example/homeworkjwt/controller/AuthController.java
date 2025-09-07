package com.example.homeworkjwt.controller;


import com.example.homeworkjwt.controller.request.LoginRequest;
import com.example.homeworkjwt.controller.request.RegisterRequest;
import com.example.homeworkjwt.controller.response.LoginResponse;
import com.example.homeworkjwt.controller.response.RegisterResponse;
import com.example.homeworkjwt.entity.UserEntity;
import com.example.homeworkjwt.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(
            @Valid @RequestBody RegisterRequest body
    ) {
        return authService.register(body);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest body
    ) {
        return authService.login(body);
    }

    @GetMapping("/getUsername/{username}")
    public UserEntity findUser(@PathVariable String username) {
        return authService.findUserByUsername((username));
    }

}
