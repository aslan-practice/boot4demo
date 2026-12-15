package com.example.boot4demo.user.vo;

import com.example.boot4demo.user.entity.UserEntity;

import java.time.LocalDateTime;

public record UserResponse(
        Long id,
        String email,
        String username,
        LocalDateTime createAt
) {

//    Entity 转 VO= View object
    public static UserResponse from(UserEntity userEntity){
        return new UserResponse(
                userEntity.getId(),
                userEntity.getEmail(),
                userEntity.getUsername(),
                userEntity.getCreateAt()
        );
    }

}
