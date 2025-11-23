package com.jociele.desafio3.service;

import com.jociele.desafio3.model.Atividade;
import com.jociele.desafio3.repository.AtividadeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AtividadeService {
    
    private final AtividadeRepository repository;
    
    @Autowired
    public AtividadeService(AtividadeRepository repository) {
        this.repository = repository;
    }
    
    public List<Atividade> listarTodos() {
        return repository.findAll();
    }
    
    public Optional<Atividade> buscarPorId(Long id) {
        return repository.findById(id);
    }
    
    public Atividade salvar(Atividade atividade) {
        return repository.save(atividade);
    }
    
    public Atividade atualizar(Long id, Atividade atividadeAtualizada) {
        return repository.findById(id)
                .map(atividade -> {
                    atividade.setNome(atividadeAtualizada.getNome());
                    atividade.setDescricao(atividadeAtualizada.getDescricao());
                    atividade.setPreco(atividadeAtualizada.getPreco());
                    atividade.setTipo(atividadeAtualizada.getTipo());
                    atividade.setDuracaoHoras(atividadeAtualizada.getDuracaoHoras());
                    atividade.setDisponivel(atividadeAtualizada.getDisponivel());
                    return repository.save(atividade);
                })
                .orElseThrow(() -> new RuntimeException("Atividade não encontrada com id: " + id));
    }
    
    public void deletar(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
        } else {
            throw new RuntimeException("Atividade não encontrada com id: " + id);
        }
    }
    
    public List<Atividade> buscarPorTipo(String tipo) {
        return repository.findByTipo(tipo);
    }
    
    public List<Atividade> buscarAtividadesDisponiveis() {
        return repository.findByDisponivelTrue();
    }
    
    public List<Atividade> buscarPorTipoDisponivel(String tipo) {
        return repository.buscarPorTipoDisponivel(tipo);
    }
    
    public List<Atividade> buscarPorFaixaPreco(BigDecimal precoMin, BigDecimal precoMax) {
        return repository.buscarPorFaixaPreco(precoMin, precoMax);
    }
}

