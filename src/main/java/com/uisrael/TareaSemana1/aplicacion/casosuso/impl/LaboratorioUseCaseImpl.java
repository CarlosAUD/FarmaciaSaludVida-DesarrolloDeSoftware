package com.uisrael.TareaSemana1.aplicacion.casosuso.impl;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana1.aplicacion.casosuso.entrada.ILaboratorioUseCase;
import com.uisrael.TareaSemana1.dominio.entidades.Laboratorio;
import com.uisrael.TareaSemana1.dominio.repositorios.ILaboratorioRepositorio;

public class LaboratorioUseCaseImpl implements ILaboratorioUseCase {
    private final ILaboratorioRepositorio laboratorioRepo;

    public LaboratorioUseCaseImpl(ILaboratorioRepositorio laboratorioRepo) {
        this.laboratorioRepo = laboratorioRepo;
    }

    @Override
    public Laboratorio crear(Laboratorio laboratorio) {
        return laboratorioRepo.guardar(laboratorio);
    }

    @Override
    public Optional<Laboratorio> buscarPorId(Long idLaboratorio) {
        return laboratorioRepo.buscarPorId(idLaboratorio);
    }

    @Override
    public List<Laboratorio> listarTodos() {
        return laboratorioRepo.listarTodos();
    }

    @Override
    public void eliminar(Long idLaboratorio) {
        laboratorioRepo.eliminar(idLaboratorio);
    }
}