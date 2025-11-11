package com.emersud.prjEmpresa.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.emersud.prjEmpresa.entities.Departamento;
import com.emersud.prjEmpresa.services.DepartamentoService;

@RestController
@RequestMapping("/departamento")
public class DepartamentoControler {
	
	
	private final DepartamentoService departamentoService;

	@Autowired
	public DepartamentoControler(DepartamentoService departamentoService) {
		this.departamentoService = departamentoService;
	}
	@GetMapping("/home")
    public String paginaInicial() {
        return "index"; // Nome do seu arquivo HTML (sem a extensão)
    }
	
	@GetMapping("/{id}")
	public ResponseEntity<Departamento> findDepartamentobyId(@PathVariable Long id) {
		Departamento departamento = departamentoService.getDepartamentoById(id);
		if (departamento != null) {
			return ResponseEntity.ok(departamento);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	public ResponseEntity<List<Departamento>> findAllDepartamentocontrol() {
		List<Departamento> departamento = departamentoService.getAllDepartamentos();
		return ResponseEntity.ok(departamento);
	}

		
	@PostMapping("/")
	public ResponseEntity<Departamento> insertDepartamentoControl(@RequestBody Departamento departamento) {
		Departamento novoDepartamento = departamentoService.saveDepartamento(departamento);
		return ResponseEntity.status(HttpStatus.CREATED).body(novoDepartamento);
	}
	
	
	@PutMapping("/{depcogigo}")
    public ResponseEntity<Departamento> updateDepartamentoControl(@PathVariable Long depcogigo, @RequestBody Departamento departamento) {
        Departamento mudaDepartamento = departamentoService.updateDepartamento(depcogigo, departamento);
        if (mudaDepartamento != null) {
            return ResponseEntity.ok(mudaDepartamento); // Retorna o objeto atualizado
        } else {
            return ResponseEntity.notFound().build(); // Retorna 404 se não encontrar o departamento
        }
    }

	@DeleteMapping("/{depcogigo}")
	public ResponseEntity<String> deleteUsuarioControl(@PathVariable Long depcogigo) {
		boolean remover = departamentoService.deleteDepartamento(depcogigo);
		if (remover) {
			return ResponseEntity.ok().body("usuario Excluido com sucesso");
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@GetMapping("/depto/{depnome}")
	public List<Departamento> buscarPorDepartamento(@PathVariable String depnome) {
		return departamentoService.buscarPorNome(depnome);
	}


}
