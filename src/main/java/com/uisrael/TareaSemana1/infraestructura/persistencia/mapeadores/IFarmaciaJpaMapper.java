package com.uisrael.TareaSemana1.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import com.uisrael.TareaSemana1.dominio.entidades.Farmacia;
import com.uisrael.TareaSemana1.infraestructura.persistencia.jpa.FarmaciaJpa;

@Mapper(componentModel = "spring")
public interface IFarmaciaJpaMapper {
    Farmacia toDomain(FarmaciaJpa entity);
    FarmaciaJpa toEntity(Farmacia farmacia);
}