package com.jociele.desafio3.repository;

import com.jociele.desafio3.model.Atividade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AtividadeRepository extends JpaRepository<Atividade, Long> {
    
    Optional<Atividade> findByNome(String nome);
    
    List<Atividade> findByTipo(String tipo);
    
    List<Atividade> findByDisponivelTrue();
    
    @Query("SELECT a FROM Atividade a WHERE a.tipo = :tipo AND a.disponivel = true")
    List<Atividade> buscarPorTipoDisponivel(@Param("tipo") String tipo);
    
    @Query("SELECT a FROM Atividade a WHERE a.preco BETWEEN :precoMin AND :precoMax AND a.disponivel = true")
    List<Atividade> buscarPorFaixaPreco(@Param("precoMin") java.math.BigDecimal precoMin, 
                                        @Param("precoMax") java.math.BigDecimal precoMax);
}

