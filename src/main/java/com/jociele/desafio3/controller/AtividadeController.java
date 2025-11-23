package com.jociele.desafio3.controller;

import com.jociele.desafio3.model.Atividade;
import com.jociele.desafio3.service.AtividadeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/atividades")
@CrossOrigin(origins = "*")
public class AtividadeController {
    
    private final AtividadeService service;
    
    @Autowired
    public AtividadeController(AtividadeService service) {
        this.service = service;
    }
    
    @GetMapping
    public ResponseEntity<List<Atividade>> listarTodos() {
        List<Atividade> atividades = service.listarTodos();
        return ResponseEntity.ok(atividades);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Atividade> buscarPorId(@PathVariable Long id) {
        Optional<Atividade> atividade = service.buscarPorId(id);
        return atividade.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<Atividade> criar(@Valid @RequestBody Atividade atividade) {
        Atividade atividadeSalva = service.salvar(atividade);
        return ResponseEntity.status(HttpStatus.CREATED).body(atividadeSalva);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Atividade> atualizar(@PathVariable Long id, @Valid @RequestBody Atividade atividade) {
        try {
            Atividade atividadeAtualizada = service.atualizar(id, atividade);
            return ResponseEntity.ok(atividadeAtualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        try {
            service.deletar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<List<Atividade>> buscarPorTipo(@PathVariable String tipo) {
        List<Atividade> atividades = service.buscarPorTipo(tipo);
        return ResponseEntity.ok(atividades);
    }
    
    @GetMapping("/disponiveis")
    public ResponseEntity<List<Atividade>> buscarAtividadesDisponiveis() {
        List<Atividade> atividades = service.buscarAtividadesDisponiveis();
        return ResponseEntity.ok(atividades);
    }
    
    @GetMapping("/tipo/{tipo}/disponiveis")
    public ResponseEntity<List<Atividade>> buscarPorTipoDisponivel(@PathVariable String tipo) {
        List<Atividade> atividades = service.buscarPorTipoDisponivel(tipo);
        return ResponseEntity.ok(atividades);
    }
    
    @GetMapping("/preco")
    public ResponseEntity<List<Atividade>> buscarPorFaixaPreco(
            @RequestParam BigDecimal precoMin,
            @RequestParam BigDecimal precoMax) {
        List<Atividade> atividades = service.buscarPorFaixaPreco(precoMin, precoMax);
        return ResponseEntity.ok(atividades);
    }
}

