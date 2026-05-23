package com.faculdade.caminhao_service;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table("caminhao")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Caminhao {

    @Id
    @Column("caminhao_id")
    private Long id;
    
    private String modelo;
    
    @Column("marca_id")
    private Long marcaId;
    
    private String placa;
    
    @Column("carga_maxima")
    private double cargaMaxima;
    
    private int ano;

    public Caminhao(AtualizacaoCaminhao dados, Long marcaId) {
        this.modelo = dados.modelo();
        this.placa = dados.placa();
        this.cargaMaxima = dados.cargaMaxima();
        this.marcaId = marcaId;
        this.ano = dados.ano();
    }
    
    public void atualizarInformacoes(AtualizacaoCaminhao dados, Long marcaId) {
        if (dados.modelo() != null) {
            this.modelo = dados.modelo();
        }
        if (dados.placa() != null) {
            this.placa = dados.placa();
        }
        if (dados.cargaMaxima() != 0) {
            this.cargaMaxima = dados.cargaMaxima();
        }
        if (marcaId != null) {
            this.marcaId = marcaId;
        }
        if (dados.ano() != 0) {
            this.ano = dados.ano();
        }
    }
    
}