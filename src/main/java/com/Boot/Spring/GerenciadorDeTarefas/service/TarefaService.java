package com.Boot.Spring.GerenciadorDeTarefas.service;

import com.Boot.Spring.GerenciadorDeTarefas.dto.TarefaRequestDTO;
import com.Boot.Spring.GerenciadorDeTarefas.dto.TarefaResponseDTO;
import com.Boot.Spring.GerenciadorDeTarefas.model.StatusTarefa;
import com.Boot.Spring.GerenciadorDeTarefas.model.Tarefa;
import org.springframework.stereotype.Service;
import com.Boot.Spring.GerenciadorDeTarefas.repository.TarefaRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TarefaService {

    private final TarefaRepository tarefaRepository;

    public TarefaService(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    public TarefaResponseDTO criar(TarefaRequestDTO dto) {

        Tarefa tarefa = new Tarefa(dto.titulo(), dto.descricao(), dto.status(), dto.prioridade(), dto.dataLimite());

        Tarefa tarefaSalva = tarefaRepository.save(tarefa);

        return converterParaDTO(tarefaSalva);
    }

    public List<TarefaResponseDTO> listarTodos() {

        List<Tarefa> tarefas = tarefaRepository.findAll();

        List<TarefaResponseDTO> resposta = new ArrayList<>();

        for (Tarefa tarefa : tarefas) {
            resposta.add(converterParaDTO(tarefa));
        }

        return resposta;
    }

    public TarefaResponseDTO buscarPorId(Long id) {

        Optional<Tarefa> tarefaEncontrada = tarefaRepository.findById(id);

        if (tarefaEncontrada.isEmpty()) {
            throw new RuntimeException("Tarefa não encontrada com id: " + id);
        }

        return converterParaDTO(tarefaEncontrada.get());
    }

    public List<TarefaResponseDTO> listarPorStatus(StatusTarefa status) {

        List<Tarefa> tarefas = tarefaRepository.findByStatus(status);

        List<TarefaResponseDTO> resposta = new ArrayList<>();

        for (Tarefa tarefa : tarefas) {
            resposta.add(converterParaDTO(tarefa));
        }

        return resposta;
    }

    public TarefaResponseDTO atualizar(Long id, TarefaRequestDTO dto) {

        Optional<Tarefa> tarefaEncontrada = tarefaRepository.findById(id);

        if (tarefaEncontrada.isEmpty()) {
            throw new RuntimeException("Tarefa não encontrada com id: " + id);
        }

        Tarefa tarefa = tarefaEncontrada.get();

        tarefa.setTitulo(dto.titulo());
        tarefa.setDescricao(dto.descricao());
        tarefa.setStatus(dto.status());
        tarefa.setPrioridade(dto.prioridade());
        tarefa.setDataLimite(dto.dataLimite());

        Tarefa tarefaAtualizada = tarefaRepository.save(tarefa);

        return converterParaDTO(tarefaAtualizada);
    }

    public void deletar(Long id) {

        if (!tarefaRepository.existsById(id)) {
            throw new RuntimeException("Tarefa não encontrada com id: " + id);
        }

        tarefaRepository.deleteById(id);
    }

    private TarefaResponseDTO converterParaDTO(Tarefa tarefa) {
        return new TarefaResponseDTO(
                tarefa.getTitulo(), tarefa.getDescricao(),
                tarefa.getStatus(), tarefa.getPrioridade(),
                tarefa.getDataLimite(), tarefa.getId(),
                tarefa.getDataCriacao()
        );
    }
}