package com.jociele.desafio3.service;

import com.jociele.desafio3.model.Hotel;
import com.jociele.desafio3.repository.HotelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class HotelService {
    
    private final HotelRepository repository;
    
    @Autowired
    public HotelService(HotelRepository repository) {
        this.repository = repository;
    }
    
    public List<Hotel> listarTodos() {
        return repository.findAll();
    }
    
    public Optional<Hotel> buscarPorId(Long id) {
        return repository.findById(id);
    }
    
    public Hotel salvar(Hotel hotel) {
        return repository.save(hotel);
    }
    
    public Hotel atualizar(Long id, Hotel hotelAtualizado) {
        return repository.findById(id)
                .map(hotel -> {
                    hotel.setNome(hotelAtualizado.getNome());
                    hotel.setEndereco(hotelAtualizado.getEndereco());
                    hotel.setDescricao(hotelAtualizado.getDescricao());
                    hotel.setPrecoPorNoite(hotelAtualizado.getPrecoPorNoite());
                    hotel.setNumeroEstrelas(hotelAtualizado.getNumeroEstrelas());
                    hotel.setDisponivel(hotelAtualizado.getDisponivel());
                    return repository.save(hotel);
                })
                .orElseThrow(() -> new RuntimeException("Hotel não encontrado com id: " + id));
    }
    
    public void deletar(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
        } else {
            throw new RuntimeException("Hotel não encontrado com id: " + id);
        }
    }
    
    public List<Hotel> buscarHoteisDisponiveis() {
        return repository.findByDisponivelTrue();
    }
    
    public List<Hotel> buscarPorEstrelas(Integer estrelas) {
        return repository.buscarPorEstrelas(estrelas);
    }
    
    public List<Hotel> buscarPorFaixaPreco(BigDecimal precoMin, BigDecimal precoMax) {
        return repository.buscarPorFaixaPreco(precoMin, precoMax);
    }
}

