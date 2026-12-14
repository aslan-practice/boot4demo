package com.example.boot4demo.user.service.impl;

import com.example.boot4demo.user.service.UserProfileClient;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class UserProfileClientImpl implements UserProfileClient {

    private final RestClient restClient;

    public UserProfileClientImpl(RestClient restClient) {
        this.restClient = restClient;
    }

    @Override
    public String getProfile(String username) {
        return restClient.get()
                .uri("/profiles/{username}", username)
                .retrieve()
                .body(String.class);
    }
}
