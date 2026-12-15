package com.uisrael.TareaSemana1.presentacion.mapeadores;

import org.mapstruct.Mapper;
import com.uisrael.TareaSemana1.dominio.entidades.Cliente;
import com.uisrael.TareaSemana1.presentacion.dto.ClienteRequestDTO;
import com.uisrael.TareaSemana1.presentacion.dto.ClienteResponseDTO;

@Mapper(componentModel = "spring")
public interface IClienteDtoMapper {
    Cliente toDomain(ClienteRequestDTO dto);
    ClienteResponseDTO toResponseDto(Cliente cliente);
}