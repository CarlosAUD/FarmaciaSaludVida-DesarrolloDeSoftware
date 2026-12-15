package com.uisrael.TareaSemana1.presentacion.mapeadores;

import org.mapstruct.Mapper;
import com.uisrael.TareaSemana1.dominio.entidades.Rol;
import com.uisrael.TareaSemana1.presentacion.dto.RolRequestDTO;
import com.uisrael.TareaSemana1.presentacion.dto.RolResponseDTO;

@Mapper(componentModel = "spring")
public interface IRolDtoMapper {
    Rol toDomain(RolRequestDTO dto);
    RolResponseDTO toResponseDto(Rol rol);
}