package com.example.boot4demo.user.service.impl;

import com.example.boot4demo.common.BusinessException;
import com.example.boot4demo.user.dto.RegisterUserRequest;
import com.example.boot4demo.user.entity.UserEntity;
import com.example.boot4demo.user.repository.UserRepository;
import com.example.boot4demo.user.service.UserService;
import com.example.boot4demo.user.vo.UserResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public UserResponse register(RegisterUserRequest request) {
        if (userRepository.existsByEmail(request.email())){
            throw new BusinessException(409, "邮箱已被注册");
        }
//        模拟 hashed
        String passwordHash = "{mockHashed}" + request.password();

        UserEntity userEntity = new UserEntity(
                request.email(),
                request.username(),
                passwordHash,
                LocalDateTime.now());
        UserEntity saved = userRepository.save(userEntity);
        return UserResponse.from(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse findById(Long id) {
        UserEntity userEntity = userRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "用户不存在"));

        return UserResponse.from(userEntity);
    }
}
