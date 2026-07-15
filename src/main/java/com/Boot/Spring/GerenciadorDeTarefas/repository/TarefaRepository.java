package com.Boot.Spring.GerenciadorDeTarefas.repository;

import com.Boot.Spring.GerenciadorDeTarefas.model.StatusTarefa;
import com.Boot.Spring.GerenciadorDeTarefas.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {

    List<Tarefa> findByStatus(StatusTarefa statusTarefa);
}
