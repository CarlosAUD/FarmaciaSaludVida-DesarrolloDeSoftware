package com.uisrael.TareaSemana1.presentacion.mapeadores;

import org.mapstruct.Mapper;
import com.uisrael.TareaSemana1.dominio.entidades.Farmacia;
import com.uisrael.TareaSemana1.presentacion.dto.FarmaciaRequestDTO;
import com.uisrael.TareaSemana1.presentacion.dto.FarmaciaResponseDTO;

@Mapper(componentModel = "spring")
public interface IFarmaciaDtoMapper {
    Farmacia toDomain(FarmaciaRequestDTO dto);
    FarmaciaResponseDTO toResponseDto(Farmacia farmacia);
}