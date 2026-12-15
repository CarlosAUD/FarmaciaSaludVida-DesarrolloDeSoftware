package com.uisrael.TareaSemana1.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana1.dominio.entidades.Farmacia;
import com.uisrael.TareaSemana1.dominio.repositorios.IFarmaciaRepositorio;
import com.uisrael.TareaSemana1.infraestructura.persistencia.jpa.FarmaciaJpa;
import com.uisrael.TareaSemana1.infraestructura.persistencia.mapeadores.IFarmaciaJpaMapper;
import com.uisrael.TareaSemana1.infraestructura.repositorios.IFarmaciaJpaRepositorio;

public class FarmaciaRepositorioImpl implements IFarmaciaRepositorio {
    private final IFarmaciaJpaRepositorio jpaRepository;
    private final IFarmaciaJpaMapper entityMapper;

    public FarmaciaRepositorioImpl(IFarmaciaJpaRepositorio jpaRepository, IFarmaciaJpaMapper entityMapper) {
        this.jpaRepository = jpaRepository;
        this.entityMapper = entityMapper;
    }

    @Override
    public Farmacia guardar(Farmacia farmacia) {
        FarmaciaJpa entity = entityMapper.toEntity(farmacia);
        FarmaciaJpa guardado = jpaRepository.save(entity);
        return entityMapper.toDomain(guardado);
    }

    @Override
    public Optional<Farmacia> buscarPorId(Long idFarmacia) {
        return jpaRepository.findById(idFarmacia).map(entityMapper::toDomain);
    }

    @Override
    public List<Farmacia> listarTodos() {
        return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
    }

    @Override
    public void eliminar(Long idFarmacia) {
        jpaRepository.deleteById(idFarmacia);
    }
}