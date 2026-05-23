package com.faculdade.caixa_service;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/caixas")
public class CaixaController {

    private final CaixaService service;

    public CaixaController(CaixaService service) {
        this.service = service;
    }

    @GetMapping
    public Flux<Caixa> listarTodas() {
        return service.listarTodas();
    }

    @GetMapping("/{id}")
    public Mono<Caixa> buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Caixa> salvar(@RequestBody Caixa caixa) {
        return service.salvar(caixa);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> deletar(@PathVariable Long id) {
        return service.deletar(id);
    }

    @PutMapping("/{id}")
public Mono<Caixa> atualizar(@PathVariable Long id, @RequestBody AtualizacaoCaixa dados) {
    return service.atualizar(id, dados);
}
}