package com.emersud.prjEmpresa.entities;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_Departamento")
public class Departamento {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long depcogigo;
	   
	private String depnome;
	

	public long getDepcogigo() {
		return depcogigo;
	}

	public void setDepcogigo(int depcogigo) {
		this.depcogigo = depcogigo;
	}

	public String getDepnome() {
		return depnome;
	}

	public void setDepnome(String depnome) {
		this.depnome = depnome;
	}


	public Departamento() {
		
	}	

	public Departamento(int depcogigo, String depnome, List<Funcionario> funcionarios) {
		super();
		this.depcogigo = depcogigo;
		this.depnome = depnome;		
	}	
	

}
