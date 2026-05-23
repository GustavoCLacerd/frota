package com.faculdade.caixa_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka // <--- Adicione esta linha aqui
public class CaixaServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CaixaServiceApplication.class, args);
	}

}
