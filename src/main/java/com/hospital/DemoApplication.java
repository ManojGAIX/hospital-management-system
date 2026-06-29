package com.hospital;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.hospital.model.User;
import com.hospital.repository.UserRepository;


@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	 @Bean
	    CommandLineRunner run(UserRepository repo, PasswordEncoder encoder) {
	        return args -> {

	            // check if already exists (important to avoid duplicates)
	            if (repo.findByUsername("doctor").isEmpty()) {

	                User user = new User();
	                user.setUsername("doctor");
	                user.setPassword(encoder.encode("doctor")); // encrypted password
	                user.setRole("DOCTOR");

	                repo.save(user);
	            }
	        };
	    }
}
