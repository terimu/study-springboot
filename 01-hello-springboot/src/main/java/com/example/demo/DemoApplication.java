package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

// @ (어노테이션) - 메타데이터, 전처리
@SpringBootApplication // -> MVC 관련 API - FrontController, HandlerMapping, ViewResolver, POJO, Repository, Service
// => @SpringBootConfiguration == @Configuration
// + @EnableAutoConfiguration -> Spring Web MVC 와 관련된 클래스 자동 구성
// + @ComponentScan -> @Controller, @Service, @Repository
public class DemoApplication {

	// 여기서부터 프로그램이 동작
	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

}
