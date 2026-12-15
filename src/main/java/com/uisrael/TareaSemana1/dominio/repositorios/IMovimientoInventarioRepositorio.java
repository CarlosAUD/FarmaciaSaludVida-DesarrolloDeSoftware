package com.uisrael.TareaSemana1.dominio.repositorios;

import java.util.List;
import com.uisrael.TareaSemana1.dominio.entidades.MovimientoInventario;

public interface IMovimientoInventarioRepositorio {
    MovimientoInventario guardar(MovimientoInventario movimiento);
    List<MovimientoInventario> listarPorLote(Long idLote);
    List<MovimientoInventario> listarTodos();
}