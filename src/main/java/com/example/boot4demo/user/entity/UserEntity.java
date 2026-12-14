package com.example.boot4demo.user.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 20)
    private String username;

    @Column(nullable = false, length = 100)
    private String password;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(nullable = false)
    private LocalDateTime createAt;

    protected UserEntity() {
        // JPA 需要无参构造方法，protected可以避免业务代码随意 new 空对象
    }

    public UserEntity(String username, String password, String email, LocalDateTime createAt) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.createAt = createAt;
    }

//    @PrePersist
//    private void prePersist(){
//        // 创建的时候填入时间
//        this.createAt = LocalDateTime.now();
//    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }

    public LocalDateTime getCreateAt() {
        return createAt;
    }
}
