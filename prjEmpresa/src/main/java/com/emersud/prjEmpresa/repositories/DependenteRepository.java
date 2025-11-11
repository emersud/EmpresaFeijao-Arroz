package com.emersud.prjEmpresa.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.emersud.prjEmpresa.entities.Dependente;

public interface DependenteRepository extends JpaRepository<Dependente, Long> {
	
	List<Dependente> findByFuncionarioFuncodigo(Long funcodigo);

}
