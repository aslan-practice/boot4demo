package com.example.boot4demo.user.service;

import com.example.boot4demo.user.dto.RegisterUserRequest;
import com.example.boot4demo.user.vo.UserResponse;

public interface UserService {

//    注册用户
    UserResponse register(RegisterUserRequest request);

//    查询用户
    UserResponse findById(Long id);

}
