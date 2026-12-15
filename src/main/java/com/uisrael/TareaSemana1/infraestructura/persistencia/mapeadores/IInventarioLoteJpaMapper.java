package com.uisrael.TareaSemana1.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import com.uisrael.TareaSemana1.dominio.entidades.InventarioLote;
import com.uisrael.TareaSemana1.infraestructura.persistencia.jpa.InventarioLoteJpa;

@Mapper(componentModel = "spring", uses = {IFarmaciaJpaMapper.class, IProductoJpaMapper.class})
public interface IInventarioLoteJpaMapper {
    InventarioLote toDomain(InventarioLoteJpa entity);
    InventarioLoteJpa toEntity(InventarioLote lote);
}