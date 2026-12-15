package com.uisrael.TareaSemana1.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import com.uisrael.TareaSemana1.dominio.entidades.Categoria;
import com.uisrael.TareaSemana1.infraestructura.persistencia.jpa.CategoriaJpa;

@Mapper(componentModel = "spring")
public interface ICategoriaJpaMapper {
    Categoria toDomain(CategoriaJpa entity);
    CategoriaJpa toEntity(Categoria categoria);
}