package com.jociele.desafio3.repository;

import com.jociele.desafio3.model.PacoteViagem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface PacoteViagemRepository extends JpaRepository<PacoteViagem, Long> {
    
    Optional<PacoteViagem> findByNome(String nome);
    
    List<PacoteViagem> findByDestinoId(Long destinoId);
    
    @Query("SELECT p FROM PacoteViagem p WHERE p.vagasDisponiveis > 0")
    List<PacoteViagem> buscarPacotesDisponiveis();
    
    @Query("SELECT p FROM PacoteViagem p WHERE p.dataInicio >= :dataInicio AND p.dataFim <= :dataFim")
    List<PacoteViagem> buscarPorPeriodo(@Param("dataInicio") LocalDate dataInicio, 
                                         @Param("dataFim") LocalDate dataFim);
    
    @Query("SELECT p FROM PacoteViagem p WHERE p.preco BETWEEN :precoMin AND :precoMax")
    List<PacoteViagem> buscarPorFaixaPreco(@Param("precoMin") java.math.BigDecimal precoMin, 
                                            @Param("precoMax") java.math.BigDecimal precoMax);
}

