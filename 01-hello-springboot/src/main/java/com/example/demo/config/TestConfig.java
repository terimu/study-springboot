package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TestConfig {

    public TestConfig(){
        System.out.println("TestConfig");
    }

    @Bean // 객체 생성
    public MyBean myBean(){
        return new MyBean();
    }
}
