package com.jociele.desafio3.controller;

import com.jociele.desafio3.model.Destino;
import com.jociele.desafio3.service.DestinoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/destinos")
@CrossOrigin(origins = "*")
public class DestinoController {
    
    private final DestinoService service;
    
    @Autowired
    public DestinoController(DestinoService service) {
        this.service = service;
    }
    
    @GetMapping
    public ResponseEntity<List<Destino>> listarTodos() {
        List<Destino> destinos = service.listarTodos();
        return ResponseEntity.ok(destinos);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Destino> buscarPorId(@PathVariable Long id) {
        Optional<Destino> destino = service.buscarPorId(id);
        return destino.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<Destino> criar(@Valid @RequestBody Destino destino) {
        Destino destinoSalvo = service.salvar(destino);
        return ResponseEntity.status(HttpStatus.CREATED).body(destinoSalvo);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Destino> atualizar(@PathVariable Long id, @Valid @RequestBody Destino destino) {
        try {
            Destino destinoAtualizado = service.atualizar(id, destino);
            return ResponseEntity.ok(destinoAtualizado);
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
    
    @GetMapping("/buscar/pais")
    public ResponseEntity<List<Destino>> buscarPorPais(@RequestParam String pais) {
        List<Destino> destinos = service.buscarPorPais(pais);
        return ResponseEntity.ok(destinos);
    }
    
    @GetMapping("/buscar/cidade")
    public ResponseEntity<List<Destino>> buscarPorCidade(@RequestParam String cidade) {
        List<Destino> destinos = service.buscarPorCidade(cidade);
        return ResponseEntity.ok(destinos);
    }
    
    @GetMapping("/buscar")
    public ResponseEntity<List<Destino>> buscarPorNome(@RequestParam String termo) {
        List<Destino> destinos = service.buscarPorNome(termo);
        return ResponseEntity.ok(destinos);
    }
}

