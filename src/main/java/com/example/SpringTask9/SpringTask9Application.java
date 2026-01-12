package com.example.SpringTask9;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class SpringTask9Application {

	public static void main(String[] args) {
		SpringApplication.run(SpringTask9Application.class, args);
	}

}
