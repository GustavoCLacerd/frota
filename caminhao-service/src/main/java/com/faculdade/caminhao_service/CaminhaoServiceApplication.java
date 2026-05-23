package com.faculdade.caminhao_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka // Adicione esta anotação
public class CaminhaoServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CaminhaoServiceApplication.class, args);
	}

}
