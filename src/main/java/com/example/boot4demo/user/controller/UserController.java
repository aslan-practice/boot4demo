package com.example.boot4demo.user.controller;

import com.example.boot4demo.common.ApiResponse;
import com.example.boot4demo.user.dto.UserRegisterRequest;
import com.example.boot4demo.user.repository.UserRepository;
import com.example.boot4demo.user.service.UserProfileClient;
import com.example.boot4demo.user.service.UserService;
import com.example.boot4demo.user.vo.UserResponse;
import jakarta.validation.Valid;
import jakarta.websocket.server.PathParam;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private UserService userService;
    private UserProfileClient userProfileClient;
    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    public UserController(UserService userService, UserProfileClient userProfileClient) {
        this.userService = userService;
        this.userProfileClient = userProfileClient;
    }

    @PostMapping
    public ApiResponse<UserResponse> post(@Valid @RequestBody UserRegisterRequest request) {

        logger.info("controller register info username={}", request.getUsername());

        UserResponse registered = userService.register(request);

        return ApiResponse.success(registered);
    }
}
