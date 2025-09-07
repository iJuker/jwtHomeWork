package com.example.homeworkjwt.controller.response;

import com.example.homeworkjwt.entity.UserEntity;
import lombok.Value;

@Value
public class RegisterResponse {
    UserEntity user;
    String token;

    public RegisterResponse(UserEntity user, String token) {
        this.user = user;
        this.token = token;
    }
}
