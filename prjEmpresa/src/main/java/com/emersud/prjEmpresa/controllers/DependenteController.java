package com.emersud.prjEmpresa.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.emersud.prjEmpresa.entities.Dependente;
import com.emersud.prjEmpresa.services.DependenteService;

@RestController
@RequestMapping("/dependente")
public class DependenteController {
	
	
	private final DependenteService dependenteService;

	@Autowired
	public DependenteController(DependenteService dependenteService) {
		this.dependenteService = dependenteService;
	}

	@PostMapping("/dependentecriar")
	public Dependente criarDependente(@RequestBody Dependente dependente) {
		return dependenteService.saveDependente(dependente);
	}

	@GetMapping
	public List<Dependente> buscarTodosDependente() {
		return dependenteService.getAllDependentes();
	}

	@GetMapping("/{id}")
	public Dependente buscarPorId(@PathVariable Long iddepe) {
		return dependenteService.getDependenteById(iddepe);
	}

	//end point para a busca
	
	@GetMapping("/funcionario/{funcodigo}")
	public List<Dependente> buscarPorFuncionario(@PathVariable Long funcodigo) {
	    return dependenteService.getDependentesByFuncionario(funcodigo);
	}


}
