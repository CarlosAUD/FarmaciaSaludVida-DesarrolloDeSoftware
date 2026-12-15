package com.uisrael.TareaSemana1.aplicacion.casosuso.entrada;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana1.dominio.entidades.Usuario;

public interface IUsuarioUseCase {
    Usuario crear(Usuario usuario);
    Optional<Usuario> buscarPorId(Long idUsuario);
    List<Usuario> listarTodos();
    void eliminar(Long idUsuario);
}