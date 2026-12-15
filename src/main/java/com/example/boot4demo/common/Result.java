package com.example.boot4demo.common;

import java.time.LocalDateTime;

public record Result<T> (
        int code,
        String message,
        T data,
        LocalDateTime timestamp
) {
    public static <T> Result<T> success(T data){
        return new Result<>(200, "OK", data, LocalDateTime.now());
    }

    public static <T> Result<T> success(String message, T data){
        return new Result<>(200, message, data, LocalDateTime.now());
    }

    public static <T> Result<T> fail(int code, String message){
        return new Result<>(code, message, null, LocalDateTime.now());
    }

    public static <T> Result<T> fail(int code, String message, T data){
        return new Result<>(code, message, data, LocalDateTime.now());
    }
}
