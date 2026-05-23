package com.faculdade.caminhao_service;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class MarcaService {
    
    private final MarcaRepository marcaRepository;
    
    public MarcaService(MarcaRepository marcaRepository) {
        this.marcaRepository = marcaRepository;
    }
    
    public Mono<Marca> salvar(Marca marca) {
        return marcaRepository.save(marca);
    }
    
    public Flux<Marca> procurarTodos() {
        return marcaRepository.findAll(Sort.by(Sort.Direction.ASC, "nome"));
    }
    
    public Mono<Void> apagarPorId(Long id) {
        return marcaRepository.deleteById(id);
    }
    
    public Mono<Marca> procurarPorId(Long id) {
        return marcaRepository.findById(id);
    }
    
    public Mono<Marca> atualizarMarca(DadosAtualizacaoMarca dados) {
        return marcaRepository.findById(dados.id())
            .switchIfEmpty(Mono.error(new RuntimeException("Marca não encontrada")))
            .flatMap(marca -> {
                marca.atualizarInformacoes(dados);
                return marcaRepository.save(marca);
            });
    }
}