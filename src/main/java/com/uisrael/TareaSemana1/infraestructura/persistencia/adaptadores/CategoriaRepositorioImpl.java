package com.uisrael.TareaSemana1.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana1.dominio.entidades.Categoria;
import com.uisrael.TareaSemana1.dominio.repositorios.ICategoriaRepositorio;
import com.uisrael.TareaSemana1.infraestructura.persistencia.jpa.CategoriaJpa;
import com.uisrael.TareaSemana1.infraestructura.persistencia.mapeadores.ICategoriaJpaMapper;
import com.uisrael.TareaSemana1.infraestructura.repositorios.ICategoriaJpaRepositorio;

public class CategoriaRepositorioImpl implements ICategoriaRepositorio {
    private final ICategoriaJpaRepositorio jpaRepository;
    private final ICategoriaJpaMapper entityMapper;

    public CategoriaRepositorioImpl(ICategoriaJpaRepositorio jpaRepository, ICategoriaJpaMapper entityMapper) {
        this.jpaRepository = jpaRepository;
        this.entityMapper = entityMapper;
    }

    @Override
    public Categoria guardar(Categoria categoria) {
        CategoriaJpa entity = entityMapper.toEntity(categoria);
        CategoriaJpa guardado = jpaRepository.save(entity);
        return entityMapper.toDomain(guardado);
    }

    @Override
    public Optional<Categoria> buscarPorId(Long idCategoria) {
        return jpaRepository.findById(idCategoria).map(entityMapper::toDomain);
    }

    @Override
    public List<Categoria> listarTodos() {
        return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
    }

    @Override
    public void eliminar(Long idCategoria) {
        jpaRepository.deleteById(idCategoria);
    }
}