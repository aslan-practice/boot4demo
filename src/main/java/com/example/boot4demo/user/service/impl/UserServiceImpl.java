package com.example.boot4demo.user.service.impl;

import com.example.boot4demo.common.BusinessException;
import com.example.boot4demo.user.dto.UserRegisterRequest;
import com.example.boot4demo.user.entity.UserEntity;
import com.example.boot4demo.user.repository.UserRepository;
import com.example.boot4demo.user.service.UserService;
import com.example.boot4demo.user.vo.UserResponse;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public UserResponse register(UserRegisterRequest request) {

        logger.info("开始注册用户，username={}, email={}", request.getUsername(), request.getEmail());

        userRepository.findByUsername(request.getUsername())
                .ifPresent(user->{
                    throw new BusinessException(40001, "用户已存在");
                });
        if(userRepository.existsByEmail(request.getEmail())){
           throw new BusinessException(40002, "email已被注册");
        }

        UserEntity userEntity = new UserEntity(
                request.getUsername(),
                request.getPassword(),
                request.getEmail(),
                LocalDateTime.now());

        UserEntity saved = userRepository.save(userEntity);

        logger.info("用户注册成功 userId={}", saved.getId());

        return new UserResponse(
                saved.getId(),
                saved.getUsername(),
                saved.getEmail(),
                saved.getCreateAt());
    }
}
