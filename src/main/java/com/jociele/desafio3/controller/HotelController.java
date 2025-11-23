package com.jociele.desafio3.controller;

import com.jociele.desafio3.model.Hotel;
import com.jociele.desafio3.service.HotelService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/hoteis")
@CrossOrigin(origins = "*")
public class HotelController {
    
    private final HotelService service;
    
    @Autowired
    public HotelController(HotelService service) {
        this.service = service;
    }
    
    @GetMapping
    public ResponseEntity<List<Hotel>> listarTodos() {
        List<Hotel> hoteis = service.listarTodos();
        return ResponseEntity.ok(hoteis);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Hotel> buscarPorId(@PathVariable Long id) {
        Optional<Hotel> hotel = service.buscarPorId(id);
        return hotel.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<Hotel> criar(@Valid @RequestBody Hotel hotel) {
        Hotel hotelSalvo = service.salvar(hotel);
        return ResponseEntity.status(HttpStatus.CREATED).body(hotelSalvo);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Hotel> atualizar(@PathVariable Long id, @Valid @RequestBody Hotel hotel) {
        try {
            Hotel hotelAtualizado = service.atualizar(id, hotel);
            return ResponseEntity.ok(hotelAtualizado);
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
    public ResponseEntity<List<Hotel>> buscarHoteisDisponiveis() {
        List<Hotel> hoteis = service.buscarHoteisDisponiveis();
        return ResponseEntity.ok(hoteis);
    }
    
    @GetMapping("/estrelas/{estrelas}")
    public ResponseEntity<List<Hotel>> buscarPorEstrelas(@PathVariable Integer estrelas) {
        List<Hotel> hoteis = service.buscarPorEstrelas(estrelas);
        return ResponseEntity.ok(hoteis);
    }
    
    @GetMapping("/preco")
    public ResponseEntity<List<Hotel>> buscarPorFaixaPreco(
            @RequestParam BigDecimal precoMin,
            @RequestParam BigDecimal precoMax) {
        List<Hotel> hoteis = service.buscarPorFaixaPreco(precoMin, precoMax);
        return ResponseEntity.ok(hoteis);
    }
}

