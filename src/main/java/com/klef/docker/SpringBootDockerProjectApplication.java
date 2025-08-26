package com.klef.docker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootDockerProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootDockerProjectApplication.class, args);
		System.out.println("Hello Docker Aspirant!");
	}

}
