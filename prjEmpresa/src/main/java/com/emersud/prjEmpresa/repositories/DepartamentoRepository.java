package com.emersud.prjEmpresa.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.emersud.prjEmpresa.entities.Departamento;

public interface DepartamentoRepository extends JpaRepository<Departamento, Long> {
	List<Departamento> findBydepnomeContaining(String depnome);

}
