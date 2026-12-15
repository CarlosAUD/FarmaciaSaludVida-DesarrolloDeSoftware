package com.uisrael.TareaSemana1.aplicacion.casosuso.impl;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana1.aplicacion.casosuso.entrada.IFarmaciaUseCase;
import com.uisrael.TareaSemana1.dominio.entidades.Farmacia;
import com.uisrael.TareaSemana1.dominio.repositorios.IFarmaciaRepositorio;

public class FarmaciaUseCaseImpl implements IFarmaciaUseCase {
    private final IFarmaciaRepositorio farmaciaRepo;

    public FarmaciaUseCaseImpl(IFarmaciaRepositorio farmaciaRepo) {
        this.farmaciaRepo = farmaciaRepo;
    }

    @Override
    public Farmacia crear(Farmacia farmacia) {
        return farmaciaRepo.guardar(farmacia);
    }

    @Override
    public Optional<Farmacia> buscarPorId(Long idFarmacia) {
        return farmaciaRepo.buscarPorId(idFarmacia);
    }

    @Override
    public List<Farmacia> listarTodos() {
        return farmaciaRepo.listarTodos();
    }

    @Override
    public void eliminar(Long idFarmacia) {
        farmaciaRepo.eliminar(idFarmacia);
    }
}