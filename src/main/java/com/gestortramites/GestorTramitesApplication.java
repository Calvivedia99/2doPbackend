package com.gestortramites;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class GestorTramitesApplication {

	public static void main(String[] args) {
		SpringApplication.run(GestorTramitesApplication.class, args);
	}

}
