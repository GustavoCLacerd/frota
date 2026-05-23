package com.faculdade.caminhao_service;

import jakarta.validation.constraints.NotNull;

public record DadosAtualizacaoMarca(
        @NotNull(message = "O ID é obrigatório para atualização")
        Long id,
        String nome,
        String pais
) {
}