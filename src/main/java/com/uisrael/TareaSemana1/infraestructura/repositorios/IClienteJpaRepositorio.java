package com.uisrael.TareaSemana1.infraestructura.repositorios;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.uisrael.TareaSemana1.infraestructura.persistencia.jpa.ClienteJpa;

public interface IClienteJpaRepositorio extends JpaRepository<ClienteJpa, Long> {
    @Query("SELECT c FROM ClienteJpa c WHERE c.identificacion = :identificacion")
    Optional<ClienteJpa> buscarPorIdentificacion(@Param("identificacion") String identificacion);
}