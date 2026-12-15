package com.uisrael.TareaSemana1.presentacion.mapeadores;

import org.mapstruct.Mapper;
import com.uisrael.TareaSemana1.dominio.entidades.Laboratorio;
import com.uisrael.TareaSemana1.presentacion.dto.LaboratorioRequestDTO;
import com.uisrael.TareaSemana1.presentacion.dto.LaboratorioResponseDTO;

@Mapper(componentModel = "spring")
public interface ILaboratorioDtoMapper {
    Laboratorio toDomain(LaboratorioRequestDTO dto);
    LaboratorioResponseDTO toResponseDto(Laboratorio laboratorio);
}