package com.issq.studentrestservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan("com.ajeet.entities")
@EnableJpaRepositories("com.ajeet.repositories")
public class StudentrestserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(StudentrestserviceApplication.class, args);
	}

}
