package com.Boot.Spring.GerenciadorDeTarefas.dto;

import com.Boot.Spring.GerenciadorDeTarefas.model.PrioridadeTarefa;
import com.Boot.Spring.GerenciadorDeTarefas.model.StatusTarefa;

import java.time.LocalDate;

public record TarefaRequestDTO(String titulo, String descricao, StatusTarefa status,
                               PrioridadeTarefa prioridade, LocalDate dataLimite) {

}
