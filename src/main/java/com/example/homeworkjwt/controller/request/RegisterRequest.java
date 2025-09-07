package com.example.homeworkjwt.controller.request;

import lombok.Value;
import jakarta.validation.constraints.NotBlank;

@Value
public class RegisterRequest {
    @NotBlank
    String email;

    @NotBlank
    String username;

    @NotBlank
    String password;

    @NotBlank
    String role;
}
