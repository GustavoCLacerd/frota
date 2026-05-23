package com.faculdade.caminhao_service;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class CaminhaoService {

    private final CaminhaoRepository caminhaoRepository;
    private final MarcaService marcaService;
    private final CaminhaoMapper caminhaoMapper;
    private final CaminhaoProducer caminhaoProducer;

    public CaminhaoService(CaminhaoRepository caminhaoRepository, 
                           MarcaService marcaService, 
                           CaminhaoMapper caminhaoMapper, 
                           CaminhaoProducer caminhaoProducer) {
        this.caminhaoRepository = caminhaoRepository;
        this.marcaService = marcaService;
        this.caminhaoMapper = caminhaoMapper;
        this.caminhaoProducer = caminhaoProducer;
    }

    public Mono<Caminhao> salvarOuAtualizar(AtualizacaoCaminhao dto) {
        return marcaService.procurarPorId(dto.marcaId())
            .switchIfEmpty(Mono.error(new RuntimeException("Marca não encontrada com ID: " + dto.marcaId())))
            .flatMap(marca -> {
                if (dto.id() != null) {
                    return caminhaoRepository.findById(dto.id())
                        .switchIfEmpty(Mono.error(new RuntimeException("Caminhão não encontrado com ID: " + dto.id())))
                        .flatMap(existente -> {
                            caminhaoMapper.updateEntityFromDto(dto, existente);
                            existente.setMarcaId(marca.getId());
                            return caminhaoRepository.save(existente);
                        });
                } else {
                    Caminhao novoCaminhao = caminhaoMapper.toEntityFromAtualizacao(dto);
                    novoCaminhao.setMarcaId(marca.getId());
                    return caminhaoRepository.save(novoCaminhao)
                        .doOnSuccess(caminhaoSalvo -> caminhaoProducer.avisarNovoCaminhao(caminhaoSalvo.getPlaca()));
                }
            });
    }

    public Flux<Caminhao> procurarTodos() {
        return caminhaoRepository.findAll(Sort.by(Sort.Direction.ASC, "modelo"));
    }

    public Mono<Void> apagarPorId(Long id) {
        return caminhaoRepository.deleteById(id);
    }

    public Mono<Caminhao> procurarPorId(Long id) {
        return caminhaoRepository.findById(id);
    }
}