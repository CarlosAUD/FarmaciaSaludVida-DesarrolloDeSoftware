package com.uisrael.TareaSemana1.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import com.uisrael.TareaSemana1.dominio.entidades.Laboratorio;
import com.uisrael.TareaSemana1.infraestructura.persistencia.jpa.LaboratorioJpa;

@Mapper(componentModel = "spring")
public interface ILaboratorioJpaMapper {
    Laboratorio toDomain(LaboratorioJpa entity);
    LaboratorioJpa toEntity(Laboratorio laboratorio);
}