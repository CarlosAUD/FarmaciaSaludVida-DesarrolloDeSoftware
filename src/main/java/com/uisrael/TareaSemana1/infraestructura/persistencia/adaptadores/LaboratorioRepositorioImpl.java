package com.uisrael.TareaSemana1.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana1.dominio.entidades.Laboratorio;
import com.uisrael.TareaSemana1.dominio.repositorios.ILaboratorioRepositorio;
import com.uisrael.TareaSemana1.infraestructura.persistencia.jpa.LaboratorioJpa;
import com.uisrael.TareaSemana1.infraestructura.persistencia.mapeadores.ILaboratorioJpaMapper;
import com.uisrael.TareaSemana1.infraestructura.repositorios.ILaboratorioJpaRepositorio;

public class LaboratorioRepositorioImpl implements ILaboratorioRepositorio {
    private final ILaboratorioJpaRepositorio jpaRepository;
    private final ILaboratorioJpaMapper entityMapper;

    public LaboratorioRepositorioImpl(ILaboratorioJpaRepositorio jpaRepository, ILaboratorioJpaMapper entityMapper) {
        this.jpaRepository = jpaRepository;
        this.entityMapper = entityMapper;
    }

    @Override
    public Laboratorio guardar(Laboratorio laboratorio) {
        LaboratorioJpa entity = entityMapper.toEntity(laboratorio);
        LaboratorioJpa guardado = jpaRepository.save(entity);
        return entityMapper.toDomain(guardado);
    }

    @Override
    public Optional<Laboratorio> buscarPorId(Long idLaboratorio) {
        return jpaRepository.findById(idLaboratorio).map(entityMapper::toDomain);
    }

    @Override
    public List<Laboratorio> listarTodos() {
        return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
    }

    @Override
    public void eliminar(Long idLaboratorio) {
        jpaRepository.deleteById(idLaboratorio);
    }
}