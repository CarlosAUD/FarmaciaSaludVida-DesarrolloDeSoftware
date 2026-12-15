package com.uisrael.TareaSemana1.presentacion.mapeadores;

import org.mapstruct.Mapper;
import com.uisrael.TareaSemana1.dominio.entidades.Categoria;
import com.uisrael.TareaSemana1.presentacion.dto.CategoriaRequestDTO;
import com.uisrael.TareaSemana1.presentacion.dto.CategoriaResponseDTO;

@Mapper(componentModel = "spring")
public interface ICategoriaDtoMapper {
    Categoria toDomain(CategoriaRequestDTO dto);
    CategoriaResponseDTO toResponseDto(Categoria categoria);
}