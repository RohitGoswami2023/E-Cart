package com.ecommerce.project;

/**
 * Spring Boot Application Main Entry Point
 *
 * Why & Where it is used:
 *   The primary bootstrap class for the E-Cart backend service.
 *   Initializes the Spring ApplicationContext, starts embedded Apache Tomcat on port 8080,
 *   scans component packages, and triggers CommandLineRunners.
 *
 * Imports & Key Dependencies:
 *   - Spring Boot: SpringApplication, @SpringBootApplication.
 *
 * Exports & Consumers:
 *   - Invoked via `mvnw spring-boot:run` or executable JAR execution.
 *
 * Project Impact:
 *   The foundation and entrypoint of the entire backend application.
 */

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SbEcomApplication {

	public static void main(String[] args) {
		SpringApplication.run(SbEcomApplication.class, args);
	}

}
