package com.uisrael.TareaSemana1.infraestructura.persistencia.mapeadores;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import com.uisrael.TareaSemana1.dominio.entidades.Pedido;
import com.uisrael.TareaSemana1.infraestructura.persistencia.jpa.PedidoJpa;

@Mapper(componentModel = "spring", uses = {IClienteJpaMapper.class, IFarmaciaJpaMapper.class, IUsuarioJpaMapper.class, IDetallePedidoJpaMapper.class})
public interface IPedidoJpaMapper {
    Pedido toDomain(PedidoJpa entity);
    PedidoJpa toEntity(Pedido pedido);

    @AfterMapping
    default void enlazarDetalles(@MappingTarget PedidoJpa pedidoJpa) {
        if (pedidoJpa.getDetalles() != null) {
            pedidoJpa.getDetalles().forEach(det -> det.setPedido(pedidoJpa));
        }
    }
}