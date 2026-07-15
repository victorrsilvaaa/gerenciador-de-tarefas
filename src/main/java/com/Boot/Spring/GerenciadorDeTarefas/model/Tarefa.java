package com.Boot.Spring.GerenciadorDeTarefas.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@NoArgsConstructor
@Getter
@Setter
@Entity
public class Tarefa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    private String descricao;

    @Enumerated(EnumType.STRING)
    private StatusTarefa status;

    @Enumerated(EnumType.STRING)
    private PrioridadeTarefa prioridade;


    private LocalDateTime dataCriacao;

    private LocalDate dataLimite;

    @PrePersist
    public void configurarDataCriacao() {

        dataCriacao = LocalDateTime.now();
    }

    public Tarefa(String titulo, String descricao, StatusTarefa status,
                  PrioridadeTarefa prioridade, LocalDate dataLimite) {

        this.titulo = titulo;
        this.descricao = descricao;
        this.status = status;
        this.prioridade = prioridade;
        this.dataLimite = dataLimite;
    }

}