package com.example.boot4demo.user.controller;

import com.example.boot4demo.common.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/users", version = "1.0")
public class UserVersionController {

    @GetMapping(path = "/version-demo")
    public ApiResponse<String> version(){
        return ApiResponse.success("1.0 version");
    }

}
