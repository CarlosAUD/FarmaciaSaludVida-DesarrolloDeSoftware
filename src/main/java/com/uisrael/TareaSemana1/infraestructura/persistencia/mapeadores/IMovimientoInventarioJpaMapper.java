package com.uisrael.TareaSemana1.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import com.uisrael.TareaSemana1.dominio.entidades.MovimientoInventario;
import com.uisrael.TareaSemana1.infraestructura.persistencia.jpa.MovimientoInventarioJpa;

@Mapper(componentModel = "spring", uses = {IInventarioLoteJpaMapper.class, IUsuarioJpaMapper.class})
public interface IMovimientoInventarioJpaMapper {
    MovimientoInventario toDomain(MovimientoInventarioJpa entity);
    MovimientoInventarioJpa toEntity(MovimientoInventario movimiento);
}