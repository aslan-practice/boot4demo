package com.example.boot4demo.user.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.client.RestTestClient;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class UserRegisterIntegrationTest {

    @LocalServerPort
    private int port;

    private RestTestClient restTestClient;

    @BeforeEach
    void setup(){
        restTestClient = RestTestClient.bindToServer()
                .baseUrl("http://localhost:"+port)
                .build();
    }

    @Test
    void shouldRegisterUserThroughHttp() {
        restTestClient.post()
                .uri("http://localhost:"+port+"/api/v1/users")
                .contentType(MediaType.APPLICATION_JSON)
                .body("""
                        {
                        "username":"integration",
                        "password":"12345678",
                        "email":"fwerewf@fwefew.com"
                        }
                        """)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.code").isEqualTo(0)
                .jsonPath("$.data.username").isEqualTo("integration");

    }


}
