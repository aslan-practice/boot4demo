package com.example.boot4demo.user.repository;

import com.example.boot4demo.user.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

// 解释： JpaRepository<UserEntity, Long>： repository操作 UserEntity 的表， Long: 主键类型
public interface UserRepository extends JpaRepository<UserEntity, Long> {

    Optional<UserEntity> findByUsername(String username);

    boolean existsByEmail(String email);

}
