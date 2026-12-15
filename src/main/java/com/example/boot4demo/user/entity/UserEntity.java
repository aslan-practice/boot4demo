package com.example.boot4demo.user.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

// user 可能是系统关键字，用 app_ 避开冲突

@Entity
@Table(name = "app_user")
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 120)
    private String email;

    @Column(nullable = false, length = 40)
    private String username;

    @Column(nullable = false, length = 120)
    private String passwordHash;

    @Column(nullable = false)
    private LocalDateTime createAt;

    protected UserEntity() {
    }

    public UserEntity(String email, String username, String passwordHash, LocalDateTime createAt) {
        this.email = email;
        this.username = username;
        this.passwordHash = passwordHash;
        this.createAt = createAt;
    }

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getUsername() {
        return username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public LocalDateTime getCreateAt() {
        return createAt;
    }
}
