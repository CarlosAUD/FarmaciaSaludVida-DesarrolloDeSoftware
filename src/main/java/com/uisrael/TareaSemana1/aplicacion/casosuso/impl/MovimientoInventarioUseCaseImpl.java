package com.uisrael.TareaSemana1.aplicacion.casosuso.impl;

import java.util.List;
import com.uisrael.TareaSemana1.aplicacion.casosuso.entrada.IMovimientoInventarioUseCase;
import com.uisrael.TareaSemana1.dominio.entidades.MovimientoInventario;
import com.uisrael.TareaSemana1.dominio.repositorios.IMovimientoInventarioRepositorio;

public class MovimientoInventarioUseCaseImpl implements IMovimientoInventarioUseCase {
    private final IMovimientoInventarioRepositorio movimientoRepo;

    public MovimientoInventarioUseCaseImpl(IMovimientoInventarioRepositorio movimientoRepo) {
        this.movimientoRepo = movimientoRepo;
    }

    @Override
    public MovimientoInventario registrarMovimiento(MovimientoInventario movimiento) {
        return movimientoRepo.guardar(movimiento);
    }

    @Override
    public List<MovimientoInventario> listarPorLote(Long idLote) {
        return movimientoRepo.listarPorLote(idLote);
    }

    @Override
    public List<MovimientoInventario> listarTodos() {
        return movimientoRepo.listarTodos();
    }
}