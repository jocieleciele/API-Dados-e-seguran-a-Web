package com.jociele.desafio3.controller;

import com.jociele.desafio3.model.PacoteViagem;
import com.jociele.desafio3.service.PacoteViagemService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/pacotes")
@CrossOrigin(origins = "*")
public class PacoteViagemController {
    
    private final PacoteViagemService service;
    
    @Autowired
    public PacoteViagemController(PacoteViagemService service) {
        this.service = service;
    }
    
    @GetMapping
    public ResponseEntity<List<PacoteViagem>> listarTodos() {
        List<PacoteViagem> pacotes = service.listarTodos();
        return ResponseEntity.ok(pacotes);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<PacoteViagem> buscarPorId(@PathVariable Long id) {
        Optional<PacoteViagem> pacote = service.buscarPorId(id);
        return pacote.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<PacoteViagem> criar(@Valid @RequestBody PacoteViagem pacote) {
        PacoteViagem pacoteSalvo = service.salvar(pacote);
        return ResponseEntity.status(HttpStatus.CREATED).body(pacoteSalvo);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<PacoteViagem> atualizar(@PathVariable Long id, @Valid @RequestBody PacoteViagem pacote) {
        try {
            PacoteViagem pacoteAtualizado = service.atualizar(id, pacote);
            return ResponseEntity.ok(pacoteAtualizado);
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
    
    @GetMapping("/disponiveis")
    public ResponseEntity<List<PacoteViagem>> buscarPacotesDisponiveis() {
        List<PacoteViagem> pacotes = service.buscarPacotesDisponiveis();
        return ResponseEntity.ok(pacotes);
    }
    
    @GetMapping("/destino/{destinoId}")
    public ResponseEntity<List<PacoteViagem>> buscarPorDestino(@PathVariable Long destinoId) {
        List<PacoteViagem> pacotes = service.buscarPorDestino(destinoId);
        return ResponseEntity.ok(pacotes);
    }
    
    @GetMapping("/periodo")
    public ResponseEntity<List<PacoteViagem>> buscarPorPeriodo(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataInicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataFim) {
        List<PacoteViagem> pacotes = service.buscarPorPeriodo(dataInicio, dataFim);
        return ResponseEntity.ok(pacotes);
    }
    
    @GetMapping("/preco")
    public ResponseEntity<List<PacoteViagem>> buscarPorFaixaPreco(
            @RequestParam BigDecimal precoMin,
            @RequestParam BigDecimal precoMax) {
        List<PacoteViagem> pacotes = service.buscarPorFaixaPreco(precoMin, precoMax);
        return ResponseEntity.ok(pacotes);
    }
}

