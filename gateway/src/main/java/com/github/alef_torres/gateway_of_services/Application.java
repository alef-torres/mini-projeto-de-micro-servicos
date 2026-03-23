package com.github.alef_torres.gateway_of_services;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	@Bean
	public RestTemplate restTemplate() {
		RestTemplate restTemplate = new RestTemplate();
		// Adiciona o cabeçalho Origin em todas as requisições para passar pelo filtro dos microserviços
		restTemplate.getInterceptors().add((request, body, execution) -> {
			request.getHeaders().set("Origin", "http://localhost:8080");
			return execution.execute(request, body);
		});
		return restTemplate;
	}
}
