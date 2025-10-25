package com.Bibler.Biblis;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EntityScan("com.Bibler.Biblis.models")
public class BiblisApplication {

	public static void main(String[] args) {
		SpringApplication.run(BiblisApplication.class, args);
	}

}
