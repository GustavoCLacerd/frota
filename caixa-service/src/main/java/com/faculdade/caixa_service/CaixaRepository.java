package com.faculdade.caixa_service;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CaixaRepository extends ReactiveCrudRepository<Caixa, Long> {

}