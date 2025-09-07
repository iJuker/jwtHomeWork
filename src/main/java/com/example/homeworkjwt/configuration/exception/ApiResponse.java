package com.example.homeworkjwt.configuration.exception;

public record ApiResponse<T>(int status, T data, String message) {
}
