package com.faculdade.caminhao_service;

import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface CaminhaoRepository extends R2dbcRepository<Caminhao, Long> {
    
    // O método que apaga o caminhão se a Caixa pedir socorro no Rollback
    Mono<Void> deleteByPlaca(String placa);

}