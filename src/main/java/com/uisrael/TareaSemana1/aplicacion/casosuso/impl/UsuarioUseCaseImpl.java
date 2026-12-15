package com.uisrael.TareaSemana1.aplicacion.casosuso.impl;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana1.aplicacion.casosuso.entrada.IUsuarioUseCase;
import com.uisrael.TareaSemana1.dominio.entidades.Usuario;
import com.uisrael.TareaSemana1.dominio.repositorios.IUsuarioRepositorio;

public class UsuarioUseCaseImpl implements IUsuarioUseCase {
    private final IUsuarioRepositorio usuarioRepo;

    public UsuarioUseCaseImpl(IUsuarioRepositorio usuarioRepo) {
        this.usuarioRepo = usuarioRepo;
    }

    @Override
    public Usuario crear(Usuario usuario) {
        return usuarioRepo.guardar(usuario);
    }

    @Override
    public Optional<Usuario> buscarPorId(Long idUsuario) {
        return usuarioRepo.buscarPorId(idUsuario);
    }

    @Override
    public List<Usuario> listarTodos() {
        return usuarioRepo.listarTodos();
    }

    @Override
    public void eliminar(Long idUsuario) {
        usuarioRepo.eliminar(idUsuario);
    }
}