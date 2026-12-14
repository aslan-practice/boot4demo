package com.example.boot4demo.user.service;

import com.example.boot4demo.user.dto.UserRegisterRequest;
import com.example.boot4demo.user.vo.UserResponse;

public interface UserService {

    UserResponse register(UserRegisterRequest request);
}
