package com.emersud.prjEmpresa.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.emersud.prjEmpresa.entities.Departamento;
import com.emersud.prjEmpresa.repositories.DepartamentoRepository;

@Service
public class DepartamentoService {

	private DepartamentoRepository departamentoRepository;

	@Autowired
	public DepartamentoService(DepartamentoRepository departamentoRepository) {
		this.departamentoRepository = departamentoRepository;
	}

	// preparando as buscas por id
	public Departamento getDepartamentoById(Long id) {
		return departamentoRepository.findById(id).orElse(null);
	}

	// preparando a busca geral
	public List<Departamento> getAllDepartamentos() {
		return departamentoRepository.findAll();
	}
	
	public List<Departamento> buscarPorNome(String depnome) {
		return departamentoRepository.findBydepnomeContaining(depnome);
	}

	public Departamento saveDepartamento(Departamento departamento) {
		return departamentoRepository.save(departamento);
	}

	public boolean deleteDepartamento(Long depcogigo) {
		Optional<Departamento> departamentoExistente = departamentoRepository.findById(depcogigo);
		if (departamentoExistente.isPresent()) {
			departamentoRepository.deleteById(depcogigo);
			return true;
		} else {
			return false;
		}
	}

	public Departamento updateDepartamento(Long depcogigo, Departamento novoDepartamento) {
		Optional<Departamento> departamentoOptional = departamentoRepository.findById(depcogigo);
		if (departamentoOptional.isPresent()) {
			Departamento departamentoExistente = departamentoOptional.get();
			departamentoExistente.setDepnome(novoDepartamento.getDepnome());
			return departamentoRepository.save(departamentoExistente);
		} else {
			return null; // Ou lançar uma exceção indicando que o funcionário não foi encontrado
		}
	}

}
