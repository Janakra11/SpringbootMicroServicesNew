package com.employee.auth;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * Auth service Application
 * provides JWT-based authentication and authorization
 */

@SpringBootApplication
@EnableDiscoveryClient
@Slf4j
public class AuthServiceApplication {

	public static void main(String[] args) {

		SpringApplication.run(AuthServiceApplication.class, args);
		log.info("========================================");
		log.info("Auth Service Started Successfully!");
		log.info("Server: http://localhost:8081");
		log.info("========================================");
	}

}
