package com.fireworks.billing;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.web.bind.annotation.GetMapping;



@EnableAutoConfiguration
@ComponentScan(basePackages = { "com.fireworks.*" })
@SpringBootApplication
@EntityScan(basePackages = {"com.fireworks.*"})
public class FireworksbillingApplication {

	public static void main(String[] args) {
		SpringApplication.run(FireworksbillingApplication.class, args);
	}

	protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
		return builder.sources(FireworksbillingApplication.class);
	}
	
	@GetMapping("/test")
	public String test() {
		return "FireworksbillingApplication Working....";
	}
}
