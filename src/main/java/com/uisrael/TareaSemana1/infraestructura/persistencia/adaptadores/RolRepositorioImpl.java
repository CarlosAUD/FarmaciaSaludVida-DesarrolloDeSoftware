package com.uisrael.TareaSemana1.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana1.dominio.entidades.Rol;
import com.uisrael.TareaSemana1.dominio.repositorios.IRolRepositorio;
import com.uisrael.TareaSemana1.infraestructura.persistencia.jpa.RolJpa;
import com.uisrael.TareaSemana1.infraestructura.persistencia.mapeadores.IRolJpaMapper;
import com.uisrael.TareaSemana1.infraestructura.repositorios.IRolJpaRepositorio;

public class RolRepositorioImpl implements IRolRepositorio {
    private final IRolJpaRepositorio jpaRepository;
    private final IRolJpaMapper entityMapper;

    public RolRepositorioImpl(IRolJpaRepositorio jpaRepository, IRolJpaMapper entityMapper) {
        this.jpaRepository = jpaRepository;
        this.entityMapper = entityMapper;
    }

    @Override
    public Rol guardar(Rol rol) {
        RolJpa entity = entityMapper.toEntity(rol);
        RolJpa guardado = jpaRepository.save(entity);
        return entityMapper.toDomain(guardado);
    }

    @Override
    public Optional<Rol> buscarPorId(Long idRol) {
        return jpaRepository.findById(idRol).map(entityMapper::toDomain);
    }

    @Override
    public List<Rol> listarTodos() {
        return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
    }

    @Override
    public void eliminar(Long idRol) {
        jpaRepository.deleteById(idRol);
    }
}