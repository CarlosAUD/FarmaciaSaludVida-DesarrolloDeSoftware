package com.uisrael.TareaSemana1.infraestructura.repositorios;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.uisrael.TareaSemana1.infraestructura.persistencia.jpa.PedidoJpa;

public interface IPedidoJpaRepositorio extends JpaRepository<PedidoJpa, Long> {
    @Query("SELECT p FROM PedidoJpa p WHERE p.estadoPedido = :estado ORDER BY p.fechaPedido DESC")
    List<PedidoJpa> listarPorEstado(@Param("estado") String estado);
}