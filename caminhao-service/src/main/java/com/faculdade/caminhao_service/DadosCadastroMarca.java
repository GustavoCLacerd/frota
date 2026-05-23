package com.faculdade.caminhao_service;

import jakarta.validation.constraints.NotBlank;

public record DadosCadastroMarca(   
        @NotBlank(message = "Nome da marca é obrigatório")
        String nome,
        String pais
) {
}