package com.uisrael.TareaSemana1.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana1.dominio.entidades.Usuario;
import com.uisrael.TareaSemana1.dominio.repositorios.IUsuarioRepositorio;
import com.uisrael.TareaSemana1.infraestructura.persistencia.jpa.UsuarioJpa;
import com.uisrael.TareaSemana1.infraestructura.persistencia.mapeadores.IUsuarioJpaMapper;
import com.uisrael.TareaSemana1.infraestructura.repositorios.IUsuarioJpaRepositorio;

public class UsuarioRepositorioImpl implements IUsuarioRepositorio {
    private final IUsuarioJpaRepositorio jpaRepository;
    private final IUsuarioJpaMapper entityMapper;

    public UsuarioRepositorioImpl(IUsuarioJpaRepositorio jpaRepository, IUsuarioJpaMapper entityMapper) {
        this.jpaRepository = jpaRepository;
        this.entityMapper = entityMapper;
    }

    @Override
    public Usuario guardar(Usuario usuario) {
        UsuarioJpa entity = entityMapper.toEntity(usuario);
        UsuarioJpa guardado = jpaRepository.save(entity);
        return entityMapper.toDomain(guardado);
    }

    @Override
    public Optional<Usuario> buscarPorId(Long idUsuario) {
        return jpaRepository.findById(idUsuario).map(entityMapper::toDomain);
    }

    @Override
    public List<Usuario> listarTodos() {
        return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
    }

    @Override
    public void eliminar(Long idUsuario) {
        jpaRepository.deleteById(idUsuario);
    }
}