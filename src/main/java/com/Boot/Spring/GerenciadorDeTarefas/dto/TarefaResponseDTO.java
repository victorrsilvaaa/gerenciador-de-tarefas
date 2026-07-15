package com.Boot.Spring.GerenciadorDeTarefas.dto;

import com.Boot.Spring.GerenciadorDeTarefas.model.PrioridadeTarefa;
import com.Boot.Spring.GerenciadorDeTarefas.model.StatusTarefa;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record TarefaResponseDTO(String titulo, String descricao, StatusTarefa status,
                                PrioridadeTarefa prioridade, LocalDate dataLimite, Long id,
                                LocalDateTime dataCriacao) {
}
