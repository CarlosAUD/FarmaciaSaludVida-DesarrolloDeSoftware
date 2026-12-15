package com.uisrael.TareaSemana1.infraestructura.persistencia.adaptadores;

import java.util.List;
import com.uisrael.TareaSemana1.dominio.entidades.MovimientoInventario;
import com.uisrael.TareaSemana1.dominio.repositorios.IMovimientoInventarioRepositorio;
import com.uisrael.TareaSemana1.infraestructura.persistencia.jpa.MovimientoInventarioJpa;
import com.uisrael.TareaSemana1.infraestructura.persistencia.mapeadores.IMovimientoInventarioJpaMapper;
import com.uisrael.TareaSemana1.infraestructura.repositorios.IMovimientoInventarioJpaRepositorio;

public class MovimientoInventarioRepositorioImpl implements IMovimientoInventarioRepositorio {
    private final IMovimientoInventarioJpaRepositorio jpaRepository;
    private final IMovimientoInventarioJpaMapper entityMapper;

    public MovimientoInventarioRepositorioImpl(IMovimientoInventarioJpaRepositorio jpaRepository, IMovimientoInventarioJpaMapper entityMapper) {
        this.jpaRepository = jpaRepository;
        this.entityMapper = entityMapper;
    }

    @Override
    public MovimientoInventario guardar(MovimientoInventario movimiento) {
        MovimientoInventarioJpa entity = entityMapper.toEntity(movimiento);
        MovimientoInventarioJpa guardado = jpaRepository.save(entity);
        return entityMapper.toDomain(guardado);
    }

    @Override
    public List<MovimientoInventario> listarPorLote(Long idLote) {
        return jpaRepository.listarPorLote(idLote).stream().map(entityMapper::toDomain).toList();
    }

    @Override
    public List<MovimientoInventario> listarTodos() {
        return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
    }
}