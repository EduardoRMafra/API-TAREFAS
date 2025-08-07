package com.trabalho.task_api.controller;

import com.trabalho.task_api.model.Tarefa;
import com.trabalho.task_api.repository.TarefaRepository;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping({ "/trabalho-api/tarefas" })
public class TarefaController {
	
	private final TarefaRepository tarefaRepository;

    public TarefaController(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    // Consultar todas as tarefas cadastradas
    @GetMapping
    public List<Tarefa> ListarTarefas() {
        return tarefaRepository.findAll();
    }

    //  Consultar tarefa por ID
    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> BuscarTarefaPorId(@PathVariable Long id) {
        Optional<Tarefa> tarefa = tarefaRepository.findById(id);
        return tarefa.map(ResponseEntity::ok)
                     .orElse(ResponseEntity.notFound().build());
    }

    // Criar nova tarefa
    @PostMapping
    public Tarefa SalvarTarefa(@RequestBody Tarefa tarefa) {
        return tarefaRepository.save(tarefa);
    }

    // Atualizar uma tarefa existente
    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> AtualizarTarefa(@PathVariable Long id, @RequestBody Tarefa tarefaAtualizada) {
        Optional<Tarefa> optionalTarefa = tarefaRepository.findById(id);

        if (optionalTarefa.isPresent()) {
            Tarefa tarefa = optionalTarefa.get();
            tarefa.setNome(tarefaAtualizada.getNome());
            tarefa.setDataEntrega(tarefaAtualizada.getDataEntrega());
            tarefa.setResponsavel(tarefaAtualizada.getResponsavel());
            return ResponseEntity.ok(tarefaRepository.save(tarefa));
        }
        
        else {
            return ResponseEntity.notFound().build();
        }
    }

    // Remover uma tarefa
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> ExcluirTarefa(@PathVariable Long id) {
        if (tarefaRepository.existsById(id)) {
        	
            tarefaRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        
        else {
            return ResponseEntity.notFound().build();
        }
    }
}
