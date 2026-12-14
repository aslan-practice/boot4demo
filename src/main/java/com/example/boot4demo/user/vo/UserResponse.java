package com.example.boot4demo.user.vo;

import java.time.LocalDateTime;

public class UserResponse {
    private final Long id;
    private final String username;
    private final String email;
    private final LocalDateTime createAt;

    public UserResponse(Long id, String username, String email, LocalDateTime createAt) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.createAt = createAt;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public LocalDateTime getCreateAt() {
        return createAt;
    }
}
