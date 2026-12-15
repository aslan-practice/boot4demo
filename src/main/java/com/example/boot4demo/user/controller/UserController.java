package com.example.boot4demo.user.controller;

import com.example.boot4demo.common.Result;
import com.example.boot4demo.user.dto.RegisterUserRequest;
import com.example.boot4demo.user.service.UserService;
import com.example.boot4demo.user.vo.UserResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api/v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<Result<UserResponse>> register(@Valid @RequestBody RegisterUserRequest registerUserRequest){
        UserResponse registered = userService.register(registerUserRequest);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(Result.success("注册成功",registered));
    }

    @GetMapping("/{id}")
    public Result<UserResponse> findById(@PathVariable Long id){
        UserResponse response = userService.findById(id);
        return Result.success(response);
    }
}
