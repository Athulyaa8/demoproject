package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.example.repo")       // <- tells Spring where to find your repository
@EntityScan(basePackages = "com.example.entity")                // <- tells Spring where your @Entity is
@ComponentScan(basePackages = {"com.example.controller", 
                               "com.example.service", 
                               "com.example.repo"})  
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

}
