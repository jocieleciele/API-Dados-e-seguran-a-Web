package com.jociele.desafio3.repository;

import com.jociele.desafio3.model.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, Long> {
    
    Optional<Hotel> findByNome(String nome);
    
    List<Hotel> findByDisponivelTrue();
    
    @Query("SELECT h FROM Hotel h WHERE h.numeroEstrelas >= :estrelas AND h.disponivel = true")
    List<Hotel> buscarPorEstrelas(@Param("estrelas") Integer estrelas);
    
    @Query("SELECT h FROM Hotel h WHERE h.precoPorNoite BETWEEN :precoMin AND :precoMax AND h.disponivel = true")
    List<Hotel> buscarPorFaixaPreco(@Param("precoMin") java.math.BigDecimal precoMin, 
                                     @Param("precoMax") java.math.BigDecimal precoMax);
}

