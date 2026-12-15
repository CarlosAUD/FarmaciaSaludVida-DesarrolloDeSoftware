package com.uisrael.TareaSemana1.infraestructura.persistencia.adaptadores;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana1.dominio.entidades.InventarioLote;
import com.uisrael.TareaSemana1.dominio.repositorios.IInventarioLoteRepositorio;
import com.uisrael.TareaSemana1.infraestructura.persistencia.jpa.InventarioLoteJpa;
import com.uisrael.TareaSemana1.infraestructura.persistencia.mapeadores.IInventarioLoteJpaMapper;
import com.uisrael.TareaSemana1.infraestructura.repositorios.IInventarioLoteJpaRepositorio;

public class InventarioLoteRepositorioImpl implements IInventarioLoteRepositorio {
    private final IInventarioLoteJpaRepositorio jpaRepository;
    private final IInventarioLoteJpaMapper entityMapper;

    public InventarioLoteRepositorioImpl(IInventarioLoteJpaRepositorio jpaRepository, IInventarioLoteJpaMapper entityMapper) {
        this.jpaRepository = jpaRepository;
        this.entityMapper = entityMapper;
    }

    @Override
    public InventarioLote guardar(InventarioLote lote) {
        InventarioLoteJpa entity = entityMapper.toEntity(lote);
        InventarioLoteJpa guardado = jpaRepository.save(entity);
        return entityMapper.toDomain(guardado);
    }

    @Override
    public Optional<InventarioLote> buscarPorId(Long idLote) {
        return jpaRepository.findById(idLote).map(entityMapper::toDomain);
    }

    @Override
    public List<InventarioLote> listarPorFarmacia(Long idFarmacia) {
        return jpaRepository.listarPorFarmacia(idFarmacia).stream().map(entityMapper::toDomain).toList();
    }

    @Override
    public List<InventarioLote> listarProximosACaducar(LocalDate fechaLimite) {
        return jpaRepository.listarProximosACaducar(fechaLimite).stream().map(entityMapper::toDomain).toList();
    }

    @Override
    public List<InventarioLote> listarTodos() {
        return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
    }

    @Override
    public void eliminar(Long idLote) {
        jpaRepository.deleteById(idLote);
    }
}