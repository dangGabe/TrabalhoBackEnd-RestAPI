package com.gabriel.apirestful.model;

import java.time.LocalDate;
import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Tarefa {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private String nome;
	private LocalDate data_entrega;
	private String responsavel;
	
	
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
	public LocalDate getData() {
		return data_entrega;
	}
	public void setData(String data_entrega) {
		this.data_entrega = LocalDate.parse(data_entrega);
	}
	public String getResponsavel() {
		return responsavel;
	}
	public void setResponsavel(String responsavel) {
		this.responsavel = responsavel;
	}
	@Override
	public String toString() {
		return "Contato [id=" + id + ", nome=" + nome + ", data de entrega=" + data_entrega + ", responsável=" + responsavel + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(data_entrega, responsavel, id, nome);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Tarefa other = (Tarefa) obj;
		return Objects.equals(data_entrega, other.data_entrega) && Objects.equals(responsavel, other.responsavel) && Objects.equals(id, other.id)
				&& Objects.equals(nome, other.nome);
	}
}