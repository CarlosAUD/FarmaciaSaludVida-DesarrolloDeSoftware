package com.uisrael.TareaSemana1.aplicacion.casosuso.impl;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana1.aplicacion.casosuso.entrada.IRolUseCase;
import com.uisrael.TareaSemana1.dominio.entidades.Rol;
import com.uisrael.TareaSemana1.dominio.repositorios.IRolRepositorio;

public class RolUseCaseImpl implements IRolUseCase {
    private final IRolRepositorio rolRepo;

    public RolUseCaseImpl(IRolRepositorio rolRepo) {
        this.rolRepo = rolRepo;
    }

    @Override
    public Rol crear(Rol rol) {
        return rolRepo.guardar(rol);
    }

    @Override
    public Optional<Rol> buscarPorId(Long idRol) {
        return rolRepo.buscarPorId(idRol);
    }

    @Override
    public List<Rol> listarTodos() {
        return rolRepo.listarTodos();
    }

    @Override
    public void eliminar(Long idRol) {
        rolRepo.eliminar(idRol);
    }
}