package com.jociele.desafio3.repository;

import com.jociele.desafio3.model.Destino;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DestinoRepository extends JpaRepository<Destino, Long> {
    
    Optional<Destino> findByNome(String nome);
    
    List<Destino> findByPais(String pais);
    
    List<Destino> findByCidade(String cidade);
    
    @Query("SELECT d FROM Destino d WHERE d.pais = :pais AND d.cidade = :cidade")
    List<Destino> buscarPorPaisECidade(@Param("pais") String pais, @Param("cidade") String cidade);
    
    @Query("SELECT d FROM Destino d WHERE LOWER(d.nome) LIKE LOWER(CONCAT('%', :termo, '%'))")
    List<Destino> buscarPorNome(@Param("termo") String termo);
}

