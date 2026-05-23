package com.faculdade.caminhao_service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class CaminhaoRollbackConsumer {

    private final CaminhaoRepository caminhaoRepository;

    public CaminhaoRollbackConsumer(CaminhaoRepository caminhaoRepository) {
        this.caminhaoRepository = caminhaoRepository;
    }

    @KafkaListener(topics = "caminhao-rollback-topic", groupId = "caminhao-rollback-group")
    public void escutarRollback(String placa) {
        System.out.println("Aviso de Rollback recebido! Apagando o caminhao com placa: " + placa);
        
        caminhaoRepository.deleteByPlaca(placa)
            .doOnSuccess(v -> System.out.println("Rollback concluido! O banco voltou ao estado original."))
            .subscribe(); // O subscribe() é obrigatório para acionar a execução no WebFlux
    }
}