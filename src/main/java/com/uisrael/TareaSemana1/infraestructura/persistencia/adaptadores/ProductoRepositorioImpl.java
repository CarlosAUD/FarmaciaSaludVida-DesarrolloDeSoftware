package com.uisrael.TareaSemana1.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana1.dominio.entidades.Producto;
import com.uisrael.TareaSemana1.dominio.repositorios.IProductoRepositorio;
import com.uisrael.TareaSemana1.infraestructura.persistencia.jpa.ProductoJpa;
import com.uisrael.TareaSemana1.infraestructura.persistencia.mapeadores.IProductoJpaMapper;
import com.uisrael.TareaSemana1.infraestructura.repositorios.IProductoJpaRepositorio;

public class ProductoRepositorioImpl implements IProductoRepositorio {
    private final IProductoJpaRepositorio jpaRepository;
    private final IProductoJpaMapper entityMapper;

    public ProductoRepositorioImpl(IProductoJpaRepositorio jpaRepository, IProductoJpaMapper entityMapper) {
        this.jpaRepository = jpaRepository;
        this.entityMapper = entityMapper;
    }

    @Override
    public Producto guardar(Producto producto) {
        ProductoJpa entity = entityMapper.toEntity(producto);
        ProductoJpa guardado = jpaRepository.save(entity);
        return entityMapper.toDomain(guardado);
    }

    @Override
    public Optional<Producto> buscarPorId(Long idProducto) {
        return jpaRepository.findById(idProducto).map(entityMapper::toDomain);
    }

    @Override
    public Optional<Producto> buscarPorCodigoBarras(String codigoBarras) {
        return jpaRepository.buscarPorCodigoBarras(codigoBarras).map(entityMapper::toDomain);
    }

    @Override
    public List<Producto> listarTodos() {
        return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
    }

    @Override
    public void eliminar(Long idProducto) {
        jpaRepository.deleteById(idProducto);
    }
}