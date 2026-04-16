package com.coforge;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.coforge")
public class StudentManagementAppSpringApplication {

	public static void main(String[] args) {
		SpringApplication.run(StudentManagementAppSpringApplication.class, args);
	}

}
