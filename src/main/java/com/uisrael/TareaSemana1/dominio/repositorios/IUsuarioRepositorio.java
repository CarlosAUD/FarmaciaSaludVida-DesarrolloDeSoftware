package com.uisrael.TareaSemana1.dominio.repositorios;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana1.dominio.entidades.Usuario;

public interface IUsuarioRepositorio {
    Usuario guardar(Usuario usuario);
    Optional<Usuario> buscarPorId(Long idUsuario);
    List<Usuario> listarTodos();
    void eliminar(Long idUsuario);
}