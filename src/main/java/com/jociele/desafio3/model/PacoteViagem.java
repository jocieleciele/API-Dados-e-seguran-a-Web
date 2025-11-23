package com.jociele.desafio3.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pacotes_viagem")
public class PacoteViagem {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Nome do pacote é obrigatório")
    @Size(min = 3, max = 100, message = "Nome deve ter entre 3 e 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nome;
    
    @Size(max = 500, message = "Descrição deve ter no máximo 500 caracteres")
    @Column(length = 500)
    private String descricao;
    
    @NotNull(message = "Preço é obrigatório")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal preco;
    
    @NotNull(message = "Data de início é obrigatória")
    @Column(name = "data_inicio", nullable = false)
    private LocalDate dataInicio;
    
    @NotNull(message = "Data de fim é obrigatória")
    @Column(name = "data_fim", nullable = false)
    private LocalDate dataFim;
    
    @NotNull(message = "Número de vagas é obrigatório")
    @Column(name = "numero_vagas", nullable = false)
    private Integer numeroVagas;
    
    @Column(name = "vagas_disponiveis")
    private Integer vagasDisponiveis;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "destino_id", nullable = false)
    private Destino destino;
    
    @ManyToMany
    @JoinTable(
        name = "pacote_hoteis",
        joinColumns = @JoinColumn(name = "pacote_id"),
        inverseJoinColumns = @JoinColumn(name = "hotel_id")
    )
    private List<Hotel> hoteis = new ArrayList<>();
    
    @ManyToMany
    @JoinTable(
        name = "pacote_atividades",
        joinColumns = @JoinColumn(name = "pacote_id"),
        inverseJoinColumns = @JoinColumn(name = "atividade_id")
    )
    private List<Atividade> atividades = new ArrayList<>();
    
    // Construtores
    public PacoteViagem() {
    }
    
    public PacoteViagem(String nome, String descricao, BigDecimal preco, 
                       LocalDate dataInicio, LocalDate dataFim, Integer numeroVagas, Destino destino) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.numeroVagas = numeroVagas;
        this.vagasDisponiveis = numeroVagas;
        this.destino = destino;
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
    
    public String getDescricao() {
        return descricao;
    }
    
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    
    public BigDecimal getPreco() {
        return preco;
    }
    
    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }
    
    public LocalDate getDataInicio() {
        return dataInicio;
    }
    
    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }
    
    public LocalDate getDataFim() {
        return dataFim;
    }
    
    public void setDataFim(LocalDate dataFim) {
        this.dataFim = dataFim;
    }
    
    public Integer getNumeroVagas() {
        return numeroVagas;
    }
    
    public void setNumeroVagas(Integer numeroVagas) {
        this.numeroVagas = numeroVagas;
    }
    
    public Integer getVagasDisponiveis() {
        return vagasDisponiveis;
    }
    
    public void setVagasDisponiveis(Integer vagasDisponiveis) {
        this.vagasDisponiveis = vagasDisponiveis;
    }
    
    public Destino getDestino() {
        return destino;
    }
    
    public void setDestino(Destino destino) {
        this.destino = destino;
    }
    
    public List<Hotel> getHoteis() {
        return hoteis;
    }
    
    public void setHoteis(List<Hotel> hoteis) {
        this.hoteis = hoteis;
    }
    
    public List<Atividade> getAtividades() {
        return atividades;
    }
    
    public void setAtividades(List<Atividade> atividades) {
        this.atividades = atividades;
    }
}

