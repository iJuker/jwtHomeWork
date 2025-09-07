package com.example.homeworkjwt.controller.request;

import lombok.Value;

@Value
public class LoginRequest {
    String username;
    String password;
}
