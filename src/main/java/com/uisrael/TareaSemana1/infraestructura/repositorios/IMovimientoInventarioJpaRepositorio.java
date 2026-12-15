package com.uisrael.TareaSemana1.infraestructura.repositorios;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.uisrael.TareaSemana1.infraestructura.persistencia.jpa.MovimientoInventarioJpa;

public interface IMovimientoInventarioJpaRepositorio extends JpaRepository<MovimientoInventarioJpa, Long> {
    @Query("SELECT m FROM MovimientoInventarioJpa m WHERE m.lote.idLote = :idLote ORDER BY m.fechaMovimiento DESC")
    List<MovimientoInventarioJpa> listarPorLote(@Param("idLote") Long idLote);
}