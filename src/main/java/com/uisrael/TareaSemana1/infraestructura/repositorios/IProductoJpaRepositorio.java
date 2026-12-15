package com.uisrael.TareaSemana1.infraestructura.repositorios;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.uisrael.TareaSemana1.infraestructura.persistencia.jpa.ProductoJpa;

public interface IProductoJpaRepositorio extends JpaRepository<ProductoJpa, Long> {
    @Query("SELECT p FROM ProductoJpa p WHERE p.codigoBarras = :codigo")
    Optional<ProductoJpa> buscarPorCodigoBarras(@Param("codigo") String codigo);
}