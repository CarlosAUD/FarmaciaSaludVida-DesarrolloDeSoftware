package com.uisrael.TareaSemana1.presentacion.mapeadores;

import java.math.BigDecimal;
import org.mapstruct.Mapper;
import com.uisrael.TareaSemana1.dominio.entidades.*;
import com.uisrael.TareaSemana1.presentacion.dto.InventarioLoteRequestDTO;
import com.uisrael.TareaSemana1.presentacion.dto.InventarioLoteResponseDTO;

@Mapper(componentModel = "spring", uses = {IFarmaciaDtoMapper.class, IProductoDtoMapper.class})
public interface IInventarioLoteDtoMapper {
    default InventarioLote toDomain(InventarioLoteRequestDTO dto) {
        if (dto == null) return null;
        Farmacia farmacia = new Farmacia(dto.getIdFarmacia(), "FARM_REF", "ZONA", "DIR", "000", true);
        Categoria categoria = new Categoria(1L, "CAT_REF", false);
        Laboratorio laboratorio = new Laboratorio(1L, "LAB_REF", "0000000000001", null, null);
        Producto producto = new Producto(dto.getIdProducto(), categoria, laboratorio, "COD_REF", "PROD_REF", "MED", BigDecimal.ONE, true);
        return new InventarioLote(null, farmacia, producto, dto.getNumeroLote(),
                dto.getFechaVencimiento(), dto.getStockActual(), dto.getStockMinimo());
    }

    InventarioLoteResponseDTO toResponseDto(InventarioLote lote);
}