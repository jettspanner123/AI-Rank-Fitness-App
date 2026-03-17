package com.acendly.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class AcendlyApplication {
	public static void main(String[] args) {
		SpringApplication.run(AcendlyApplication.class, args);
	}
}