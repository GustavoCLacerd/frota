package com.faculdade.caminhao_service;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table("marca")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of ="id")
public class Marca {
    
    @Id
    @Column("marca_id")
    private long id;
    
    private String nome;
    private String pais;
    
    public Marca(DadosCadastroMarca dados) {
        this.nome = dados.nome();
        this.pais = dados.pais();
    }
    
    public void atualizarInformacoes(@Valid DadosAtualizacaoMarca dados) {
        if (dados.nome() != null) {
            this.nome = dados.nome();
            this.pais = dados.pais();
        }
    }
}