package com.example.ia;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableAsync
@SpringBootApplication
public class IaManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(IaManagementApplication.class, args);
	}

}
