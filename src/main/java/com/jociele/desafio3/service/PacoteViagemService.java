package com.jociele.desafio3.service;

import com.jociele.desafio3.model.Destino;
import com.jociele.desafio3.model.PacoteViagem;
import com.jociele.desafio3.repository.DestinoRepository;
import com.jociele.desafio3.repository.PacoteViagemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PacoteViagemService {
    
    private final PacoteViagemRepository repository;
    private final DestinoRepository destinoRepository;
    
    @Autowired
    public PacoteViagemService(PacoteViagemRepository repository, DestinoRepository destinoRepository) {
        this.repository = repository;
        this.destinoRepository = destinoRepository;
    }
    
    public List<PacoteViagem> listarTodos() {
        return repository.findAll();
    }
    
    public Optional<PacoteViagem> buscarPorId(Long id) {
        return repository.findById(id);
    }
    
    public PacoteViagem salvar(PacoteViagem pacote) {
        if (pacote.getDestino() != null && pacote.getDestino().getId() != null) {
            Destino destino = destinoRepository.findById(pacote.getDestino().getId())
                    .orElseThrow(() -> new RuntimeException("Destino não encontrado"));
            pacote.setDestino(destino);
        }
        
        if (pacote.getVagasDisponiveis() == null) {
            pacote.setVagasDisponiveis(pacote.getNumeroVagas());
        }
        
        return repository.save(pacote);
    }
    
    public PacoteViagem atualizar(Long id, PacoteViagem pacoteAtualizado) {
        return repository.findById(id)
                .map(pacote -> {
                    pacote.setNome(pacoteAtualizado.getNome());
                    pacote.setDescricao(pacoteAtualizado.getDescricao());
                    pacote.setPreco(pacoteAtualizado.getPreco());
                    pacote.setDataInicio(pacoteAtualizado.getDataInicio());
                    pacote.setDataFim(pacoteAtualizado.getDataFim());
                    pacote.setNumeroVagas(pacoteAtualizado.getNumeroVagas());
                    pacote.setVagasDisponiveis(pacoteAtualizado.getVagasDisponiveis());
                    
                    if (pacoteAtualizado.getDestino() != null && pacoteAtualizado.getDestino().getId() != null) {
                        Destino destino = destinoRepository.findById(pacoteAtualizado.getDestino().getId())
                                .orElseThrow(() -> new RuntimeException("Destino não encontrado"));
                        pacote.setDestino(destino);
                    }
                    
                    return repository.save(pacote);
                })
                .orElseThrow(() -> new RuntimeException("Pacote não encontrado com id: " + id));
    }
    
    public void deletar(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
        } else {
            throw new RuntimeException("Pacote não encontrado com id: " + id);
        }
    }
    
    public List<PacoteViagem> buscarPacotesDisponiveis() {
        return repository.buscarPacotesDisponiveis();
    }
    
    public List<PacoteViagem> buscarPorDestino(Long destinoId) {
        return repository.findByDestinoId(destinoId);
    }
    
    public List<PacoteViagem> buscarPorPeriodo(LocalDate dataInicio, LocalDate dataFim) {
        return repository.buscarPorPeriodo(dataInicio, dataFim);
    }
    
    public List<PacoteViagem> buscarPorFaixaPreco(BigDecimal precoMin, BigDecimal precoMax) {
        return repository.buscarPorFaixaPreco(precoMin, precoMax);
    }
}

