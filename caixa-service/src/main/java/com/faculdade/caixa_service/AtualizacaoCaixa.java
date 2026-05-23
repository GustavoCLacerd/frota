package com.faculdade.caixa_service;

public record AtualizacaoCaixa(
    Long id,
    Integer altura,
    Integer largura,
    Integer comprimento,
    String material
) {
}