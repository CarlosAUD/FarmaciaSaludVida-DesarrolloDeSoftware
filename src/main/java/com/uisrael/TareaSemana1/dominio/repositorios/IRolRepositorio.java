package com.uisrael.TareaSemana1.dominio.repositorios;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana1.dominio.entidades.Rol;

public interface IRolRepositorio {
    Rol guardar(Rol rol);
    Optional<Rol> buscarPorId(Long idRol);
    List<Rol> listarTodos();
    void eliminar(Long idRol);
}