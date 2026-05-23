package com.faculdade.caminhao_service;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/marcas")
public class MarcaController {

    private final MarcaService marcaService;

    public MarcaController(MarcaService marcaService) {
        this.marcaService = marcaService;
    }

    @GetMapping
    public Flux<Marca> listarTodas() {
        return marcaService.procurarTodos();
    }

    @GetMapping("/{id}")
    public Mono<Marca> buscarPorId(@PathVariable Long id) {
        return marcaService.procurarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Marca> salvar(@RequestBody @Valid DadosCadastroMarca dados) {
        return marcaService.salvar(new Marca(dados));
    }

    @PutMapping
    public Mono<Marca> atualizar(@RequestBody @Valid DadosAtualizacaoMarca dados) {
        return marcaService.atualizarMarca(dados);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> deletar(@PathVariable Long id) {
        return marcaService.apagarPorId(id);
    }
}