package com.uisrael.TareaSemana1.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import com.uisrael.TareaSemana1.dominio.entidades.Rol;
import com.uisrael.TareaSemana1.infraestructura.persistencia.jpa.RolJpa;

@Mapper(componentModel = "spring")
public interface IRolJpaMapper {
    Rol toDomain(RolJpa entity);
    RolJpa toEntity(Rol rol);
}