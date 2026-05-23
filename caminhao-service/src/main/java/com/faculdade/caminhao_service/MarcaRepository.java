package com.faculdade.caminhao_service;

import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MarcaRepository extends R2dbcRepository<Marca, Long> {

}