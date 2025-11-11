package com.emersud.prjEmpresa.entities;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_Dependente")
public class Dependente {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long iddepe;

	@Column(name = "depenome")
	private String depenome;

	@DateTimeFormat(pattern = "dd/MM/yyyy")
	private LocalDate depenascimento;

	@ManyToOne
	private Funcionario funcionario;

	public Dependente() {

	}

	public Dependente(long iddepe, String depenome, LocalDate depenascimento, Funcionario funcionario) {
		super();
		this.iddepe = iddepe;
		this.depenome = depenome;
		this.depenascimento = depenascimento;
		this.funcionario = funcionario;
	}

	public long getIddepe() {
		return iddepe;
	}

	public void setIddepe(long iddepe) {
		this.iddepe = iddepe;
	}

	public String getDepenome() {
		return depenome;
	}

	public void setDepenome(String depenome) {
		this.depenome = depenome;
	}

	public LocalDate getDepenascimento() {
		return depenascimento;
	}

	public void setDepenascimento(LocalDate depenascimento) {
		this.depenascimento = depenascimento;
	}

	public Funcionario getFuncionario() {
		return funcionario;
	}

	public void setFuncionario(Funcionario funcionario) {
		this.funcionario = funcionario;
	}

}
