package com.uisrael.TareaSemana1.aplicacion.casosuso.impl;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana1.aplicacion.casosuso.entrada.ICategoriaUseCase;
import com.uisrael.TareaSemana1.dominio.entidades.Categoria;
import com.uisrael.TareaSemana1.dominio.repositorios.ICategoriaRepositorio;

public class CategoriaUseCaseImpl implements ICategoriaUseCase {
    private final ICategoriaRepositorio categoriaRepo;

    public CategoriaUseCaseImpl(ICategoriaRepositorio categoriaRepo) {
        this.categoriaRepo = categoriaRepo;
    }

    @Override
    public Categoria crear(Categoria categoria) {
        return categoriaRepo.guardar(categoria);
    }

    @Override
    public Optional<Categoria> buscarPorId(Long idCategoria) {
        return categoriaRepo.buscarPorId(idCategoria);
    }

    @Override
    public List<Categoria> listarTodos() {
        return categoriaRepo.listarTodos();
    }

    @Override
    public void eliminar(Long idCategoria) {
        categoriaRepo.eliminar(idCategoria);
    }
}