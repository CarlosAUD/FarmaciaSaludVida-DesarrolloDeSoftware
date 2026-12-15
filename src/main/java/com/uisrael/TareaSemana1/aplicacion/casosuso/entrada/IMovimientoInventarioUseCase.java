package com.uisrael.TareaSemana1.aplicacion.casosuso.entrada;

import java.util.List;
import com.uisrael.TareaSemana1.dominio.entidades.MovimientoInventario;

public interface IMovimientoInventarioUseCase {
    MovimientoInventario registrarMovimiento(MovimientoInventario movimiento);
    List<MovimientoInventario> listarPorLote(Long idLote);
    List<MovimientoInventario> listarTodos();
}