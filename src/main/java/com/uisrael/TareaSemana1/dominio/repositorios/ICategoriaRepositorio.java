package com.uisrael.TareaSemana1.dominio.repositorios;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana1.dominio.entidades.Categoria;

public interface ICategoriaRepositorio {
    Categoria guardar(Categoria categoria);
    Optional<Categoria> buscarPorId(Long idCategoria);
    List<Categoria> listarTodos();
    void eliminar(Long idCategoria);
}