package com.uisrael.TareaSemana1.aplicacion.casosuso.entrada;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana1.dominio.entidades.Rol;

public interface IRolUseCase {
    Rol crear(Rol rol);
    Optional<Rol> buscarPorId(Long idRol);
    List<Rol> listarTodos();
    void eliminar(Long idRol);
}