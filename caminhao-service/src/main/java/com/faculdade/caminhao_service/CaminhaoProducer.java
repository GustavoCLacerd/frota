package com.faculdade.caminhao_service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class CaminhaoProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    // Busca o nome lá do arquivo application.properties
    @Value("${kafka.topic.caminhao}")
    private String topico;

    public CaminhaoProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void avisarNovoCaminhao(String placa) {
        String mensagem = "Novo caminhao registrado com a placa: " + placa;
        // Usa a variável 'topico' que buscamos acima
        kafkaTemplate.send(topico, mensagem);
    }
}