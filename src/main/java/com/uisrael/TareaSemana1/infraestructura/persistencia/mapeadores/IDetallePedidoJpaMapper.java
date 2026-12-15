package com.uisrael.TareaSemana1.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.uisrael.TareaSemana1.dominio.entidades.DetallePedido;
import com.uisrael.TareaSemana1.infraestructura.persistencia.jpa.DetallePedidoJpa;

@Mapper(componentModel = "spring", uses = {IInventarioLoteJpaMapper.class})
public interface IDetallePedidoJpaMapper {
    DetallePedido toDomain(DetallePedidoJpa entity);

    @Mapping(target = "pedido", ignore = true)
    DetallePedidoJpa toEntity(DetallePedido detalle);
}