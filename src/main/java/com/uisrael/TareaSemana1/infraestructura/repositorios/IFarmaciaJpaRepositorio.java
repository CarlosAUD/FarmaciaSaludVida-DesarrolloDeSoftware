package com.uisrael.TareaSemana1.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import com.uisrael.TareaSemana1.infraestructura.persistencia.jpa.FarmaciaJpa;

public interface IFarmaciaJpaRepositorio extends JpaRepository<FarmaciaJpa, Long> {
}