package com.example.like_ui_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class LikeUiBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(LikeUiBackendApplication.class, args);
	}
}
