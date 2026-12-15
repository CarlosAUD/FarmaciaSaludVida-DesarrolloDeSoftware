package com.uisrael.TareaSemana1.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import com.uisrael.TareaSemana1.dominio.entidades.Producto;
import com.uisrael.TareaSemana1.infraestructura.persistencia.jpa.ProductoJpa;

@Mapper(componentModel = "spring", uses = {ICategoriaJpaMapper.class, ILaboratorioJpaMapper.class})
public interface IProductoJpaMapper {
    Producto toDomain(ProductoJpa entity);
    ProductoJpa toEntity(Producto producto);
}