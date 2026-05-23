package com.faculdade.caixa_service;

import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class CaixaService {

    private final CaixaRepository repository;

    public CaixaService(CaixaRepository repository) {
        this.repository = repository;
    }

    public Flux<Caixa> listarTodas() {
        return repository.findAll();
    }

    public Mono<Caixa> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Mono<Caixa> salvar(Caixa caixa) {
        return repository.save(caixa);
    }

    public Mono<Void> deletar(Long id) {
        return repository.deleteById(id);
    }

    public Mono<Caixa> atualizar(Long id, AtualizacaoCaixa dados) {
    return repository.findById(id)
        .flatMap(caixaExistente -> {
            caixaExistente.setAltura(dados.altura());
            caixaExistente.setLargura(dados.largura());
            caixaExistente.setComprimento(dados.comprimento());
            caixaExistente.setMaterial(dados.material());
            return repository.save(caixaExistente);
        });
}
}