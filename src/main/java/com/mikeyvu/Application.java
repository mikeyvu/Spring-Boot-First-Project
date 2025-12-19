package com.mikeyvu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
//This is the basic Spring Boot application annotation to run any Spring Boot application
//Spring Boot is all about annotations
@RestController
public class Application {

	public static void main(String[] args) {

		SpringApplication.run(Application.class, args);
	}

	@GetMapping
	public String helloWorld() {
		return "Hello World from Spring Boot";
	}

}
