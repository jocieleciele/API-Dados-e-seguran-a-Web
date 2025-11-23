package com.jociele.desafio3.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "hoteis")
public class Hotel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Nome do hotel é obrigatório")
    @Size(min = 3, max = 100, message = "Nome deve ter entre 3 e 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nome;
    
    @NotBlank(message = "Endereço é obrigatório")
    @Size(max = 200, message = "Endereço deve ter no máximo 200 caracteres")
    @Column(nullable = false, length = 200)
    private String endereco;
    
    @Size(max = 500, message = "Descrição deve ter no máximo 500 caracteres")
    @Column(length = 500)
    private String descricao;
    
    @NotNull(message = "Preço por noite é obrigatório")
    @Column(name = "preco_por_noite", nullable = false, precision = 10, scale = 2)
    private BigDecimal precoPorNoite;
    
    @Column(name = "numero_estrelas")
    private Integer numeroEstrelas;
    
    @Column(name = "disponivel")
    private Boolean disponivel = true;
    
    @ManyToMany(mappedBy = "hoteis")
    private List<PacoteViagem> pacotes = new ArrayList<>();
    
    // Construtores
    public Hotel() {
    }
    
    public Hotel(String nome, String endereco, String descricao, BigDecimal precoPorNoite, Integer numeroEstrelas) {
        this.nome = nome;
        this.endereco = endereco;
        this.descricao = descricao;
        this.precoPorNoite = precoPorNoite;
        this.numeroEstrelas = numeroEstrelas;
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
    
    public String getEndereco() {
        return endereco;
    }
    
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
    
    public String getDescricao() {
        return descricao;
    }
    
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    
    public BigDecimal getPrecoPorNoite() {
        return precoPorNoite;
    }
    
    public void setPrecoPorNoite(BigDecimal precoPorNoite) {
        this.precoPorNoite = precoPorNoite;
    }
    
    public Integer getNumeroEstrelas() {
        return numeroEstrelas;
    }
    
    public void setNumeroEstrelas(Integer numeroEstrelas) {
        this.numeroEstrelas = numeroEstrelas;
    }
    
    public Boolean getDisponivel() {
        return disponivel;
    }
    
    public void setDisponivel(Boolean disponivel) {
        this.disponivel = disponivel;
    }
    
    public List<PacoteViagem> getPacotes() {
        return pacotes;
    }
    
    public void setPacotes(List<PacoteViagem> pacotes) {
        this.pacotes = pacotes;
    }
}

