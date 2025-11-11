package com.emersud.prjEmpresa.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.emersud.prjEmpresa.entities.Dependente;
import com.emersud.prjEmpresa.repositories.DependenteRepository;
@Service
public class DependenteService {
	
	@Autowired
	private DependenteRepository dependenteRepository;
	

	public List<Dependente> getAllDependentes() {
		return dependenteRepository.findAll();
	}
	
	public Dependente getDependenteById(long iddepe) {
		return dependenteRepository.findById(iddepe).orElse(null);
	}

	public Dependente saveDependente(Dependente dependente) {
		return dependenteRepository.save(dependente);
	}

	//listar dependentes por funcionario
	public List<Dependente> getDependentesByFuncionario(Long funcodigo) {
	    return dependenteRepository.findByFuncionarioFuncodigo(funcodigo);
	}
	


}
