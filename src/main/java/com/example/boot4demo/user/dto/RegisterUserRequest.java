package com.example.boot4demo.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterUserRequest(

        @NotBlank(message = "邮箱不能为空")
        @Email(message = "邮箱格式不正确")
        String email,

        @NotBlank(message = "用户名不为空")
        @Size(min = 3, max = 20, message = "用户名长度在3到20个字符之间")
        String username,

        @NotBlank(message = "密码不为空")
        @Size(min = 8, max = 32, message = "密码长度在3到20个字符之间")
        String password

) {
}
