package com.uisrael.TareaSemana1.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import com.uisrael.TareaSemana1.infraestructura.persistencia.jpa.LaboratorioJpa;

public interface ILaboratorioJpaRepositorio extends JpaRepository<LaboratorioJpa, Long> {
}