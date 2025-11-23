package com.jociele.desafio3.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "destinos")
public class Destino {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Nome do destino é obrigatório")
    @Size(min = 3, max = 100, message = "Nome deve ter entre 3 e 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nome;
    
    @NotBlank(message = "País é obrigatório")
    @Size(max = 50, message = "País deve ter no máximo 50 caracteres")
    @Column(nullable = false, length = 50)
    private String pais;
    
    @NotBlank(message = "Cidade é obrigatória")
    @Size(max = 50, message = "Cidade deve ter no máximo 50 caracteres")
    @Column(nullable = false, length = 50)
    private String cidade;
    
    @Size(max = 500, message = "Descrição deve ter no máximo 500 caracteres")
    @Column(length = 500)
    private String descricao;
    
    @NotNull(message = "Preço médio é obrigatório")
    @Column(name = "preco_medio", nullable = false, precision = 10, scale = 2)
    private BigDecimal precoMedio;
    
    @OneToMany(mappedBy = "destino", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PacoteViagem> pacotes = new ArrayList<>();
    
    // Construtores
    public Destino() {
    }
    
    public Destino(String nome, String pais, String cidade, String descricao, BigDecimal precoMedio) {
        this.nome = nome;
        this.pais = pais;
        this.cidade = cidade;
        this.descricao = descricao;
        this.precoMedio = precoMedio;
    }
    
    // Getters e Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String getPais() {
        return pais;
    }
    
    public void setPais(String pais) {
        this.pais = pais;
    }
    
    public String getCidade() {
        return cidade;
    }
    
    public void setCidade(String cidade) {
        this.cidade = cidade;
    }
    
    public String getDescricao() {
        return descricao;
    }
    
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    
    public BigDecimal getPrecoMedio() {
        return precoMedio;
    }
    
    public void setPrecoMedio(BigDecimal precoMedio) {
        this.precoMedio = precoMedio;
    }
    
    public List<PacoteViagem> getPacotes() {
        return pacotes;
    }
    
    public void setPacotes(List<PacoteViagem> pacotes) {
        this.pacotes = pacotes;
    }
}

