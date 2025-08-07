package com.trabalho.task_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.trabalho.task_api.model.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
}
