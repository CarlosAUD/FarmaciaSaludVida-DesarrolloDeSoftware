package com.uisrael.TareaSemana1.infraestructura.repositorios;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.uisrael.TareaSemana1.infraestructura.persistencia.jpa.InventarioLoteJpa;

public interface IInventarioLoteJpaRepositorio extends JpaRepository<InventarioLoteJpa, Long> {
    @Query("SELECT l FROM InventarioLoteJpa l WHERE l.farmacia.idFarmacia = :idFarmacia")
    List<InventarioLoteJpa> listarPorFarmacia(@Param("idFarmacia") Long idFarmacia);

    @Query("SELECT l FROM InventarioLoteJpa l WHERE l.fechaVencimiento <= :fechaLimite ORDER BY l.fechaVencimiento ASC")
    List<InventarioLoteJpa> listarProximosACaducar(@Param("fechaLimite") LocalDate fechaLimite);
}