package com.uisrael.TareaSemana1.aplicacion.casosuso.entrada;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana1.dominio.entidades.Categoria;

public interface ICategoriaUseCase {
    Categoria crear(Categoria categoria);
    Optional<Categoria> buscarPorId(Long idCategoria);
    List<Categoria> listarTodos();
    void eliminar(Long idCategoria);
}