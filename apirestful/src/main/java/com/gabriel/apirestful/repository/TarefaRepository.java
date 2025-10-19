package com.gabriel.apirestful.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gabriel.apirestful.model.Tarefa;

@Repository
public interface TarefaRepository extends JpaRepository <Tarefa, Long>{

}