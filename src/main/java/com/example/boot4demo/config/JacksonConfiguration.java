package com.example.boot4demo.config;

import org.springframework.boot.jackson.autoconfigure.JsonMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tools.jackson.databind.SerializationFeature;

@Configuration
public class JacksonConfiguration {

    @Bean
    public JsonMapperBuilderCustomizer jsonMapperBuilderCustomizer(){
//        json缩进
        return jsonMapperBuilder -> jsonMapperBuilder.enable(SerializationFeature.INDENT_OUTPUT);
    }

}
