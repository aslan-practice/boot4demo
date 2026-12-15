package com.example.boot4demo.user.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VersionPingController {

    public record PingResponse (
            String version,
            String message
    ){
    }

    @GetMapping(value = "/api/ping", version = "1.0")
    public PingResponse pingV1(){
        return new PingResponse("1.0","pong");
    }


    @GetMapping(value = "/api/ping", version = "1.1")
    public PingResponse pingV11(){
        return new PingResponse("1.1","pong with version 1.1 API");
    }
}
