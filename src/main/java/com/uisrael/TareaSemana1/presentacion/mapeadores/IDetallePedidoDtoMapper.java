package com.uisrael.TareaSemana1.presentacion.mapeadores;

import org.mapstruct.Mapper;
import com.uisrael.TareaSemana1.dominio.entidades.DetallePedido;
import com.uisrael.TareaSemana1.presentacion.dto.DetallePedidoResponseDTO;

@Mapper(componentModel = "spring", uses = {IInventarioLoteDtoMapper.class})
public interface IDetallePedidoDtoMapper {
    DetallePedidoResponseDTO toResponseDto(DetallePedido detalle);
}