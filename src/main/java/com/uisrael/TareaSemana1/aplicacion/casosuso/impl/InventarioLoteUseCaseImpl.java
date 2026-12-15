package com.uisrael.TareaSemana1.aplicacion.casosuso.impl;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana1.aplicacion.casosuso.entrada.IInventarioLoteUseCase;
import com.uisrael.TareaSemana1.dominio.entidades.InventarioLote;
import com.uisrael.TareaSemana1.dominio.repositorios.IInventarioLoteRepositorio;

public class InventarioLoteUseCaseImpl implements IInventarioLoteUseCase {
    private final IInventarioLoteRepositorio loteRepo;

    public InventarioLoteUseCaseImpl(IInventarioLoteRepositorio loteRepo) {
        this.loteRepo = loteRepo;
    }

    @Override
    public InventarioLote registrarLote(InventarioLote lote) {
        if (!lote.getFechaVencimiento().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("No se puede ingresar un lote ya caducado (RN-02)");
        }
        return loteRepo.guardar(lote);
    }

    @Override
    public Optional<InventarioLote> buscarPorId(Long idLote) {
        return loteRepo.buscarPorId(idLote);
    }

    @Override
    public List<InventarioLote> listarPorFarmacia(Long idFarmacia) {
        return loteRepo.listarPorFarmacia(idFarmacia);
    }

    @Override
    public List<InventarioLote> listarProximosACaducar(int dias) {
        LocalDate fechaLimite = LocalDate.now().plusDays(dias > 0 ? dias : 30);
        return loteRepo.listarProximosACaducar(fechaLimite);
    }

    @Override
    public List<InventarioLote> listarTodos() {
        return loteRepo.listarTodos();
    }

    @Override
    public void eliminar(Long idLote) {
        loteRepo.eliminar(idLote);
    }
}