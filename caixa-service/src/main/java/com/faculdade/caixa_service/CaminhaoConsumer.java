package com.faculdade.caixa_service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class CaminhaoConsumer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public CaminhaoConsumer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @KafkaListener(topics = "${kafka.topic.caminhao}", groupId = "frota-group")
    public void escutarAvisoCaminhao(String mensagem) {
        System.out.println("Aviso recebido na Caixa: " + mensagem);
        
        try {
            throw new RuntimeException("Erro forçado no banco da Caixa!");
        } catch (Exception e) {
            System.out.println("Falha detectada na Caixa! Iniciando Rollback...");
            
            String placa = mensagem.replace("Novo caminhao registrado com a placa: ", "").trim();
            
            kafkaTemplate.send("caminhao-rollback-topic", placa);
        }
    }
}