package com.jociele.desafio3.service;

import com.jociele.desafio3.model.Destino;
import com.jociele.desafio3.repository.DestinoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class DestinoService {
    
    private final DestinoRepository repository;
    
    @Autowired
    public DestinoService(DestinoRepository repository) {
        this.repository = repository;
    }
    
    public List<Destino> listarTodos() {
        return repository.findAll();
    }
    
    public Optional<Destino> buscarPorId(Long id) {
        return repository.findById(id);
    }
    
    public Destino salvar(Destino destino) {
        return repository.save(destino);
    }
    
    public Destino atualizar(Long id, Destino destinoAtualizado) {
        return repository.findById(id)
                .map(destino -> {
                    destino.setNome(destinoAtualizado.getNome());
                    destino.setPais(destinoAtualizado.getPais());
                    destino.setCidade(destinoAtualizado.getCidade());
                    destino.setDescricao(destinoAtualizado.getDescricao());
                    destino.setPrecoMedio(destinoAtualizado.getPrecoMedio());
                    return repository.save(destino);
                })
                .orElseThrow(() -> new RuntimeException("Destino não encontrado com id: " + id));
    }
    
    public void deletar(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
        } else {
            throw new RuntimeException("Destino não encontrado com id: " + id);
        }
    }
    
    public List<Destino> buscarPorPais(String pais) {
        return repository.findByPais(pais);
    }
    
    public List<Destino> buscarPorCidade(String cidade) {
        return repository.findByCidade(cidade);
    }
    
    public List<Destino> buscarPorNome(String termo) {
        return repository.buscarPorNome(termo);
    }
}

