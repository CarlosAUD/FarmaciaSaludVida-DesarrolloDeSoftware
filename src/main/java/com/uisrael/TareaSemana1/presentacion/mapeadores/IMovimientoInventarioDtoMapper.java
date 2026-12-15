package com.uisrael.TareaSemana1.presentacion.mapeadores;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import org.mapstruct.Mapper;
import com.uisrael.TareaSemana1.dominio.entidades.*;
import com.uisrael.TareaSemana1.presentacion.dto.MovimientoInventarioRequestDTO;
import com.uisrael.TareaSemana1.presentacion.dto.MovimientoInventarioResponseDTO;

@Mapper(componentModel = "spring", uses = {IInventarioLoteDtoMapper.class, IUsuarioDtoMapper.class})
public interface IMovimientoInventarioDtoMapper {
    default MovimientoInventario toDomain(MovimientoInventarioRequestDTO dto) {
        if (dto == null) return null;
        Farmacia farmacia = new Farmacia(1L, "FARM_REF", "ZONA", "DIR", "000", true);
        Categoria categoria = new Categoria(1L, "CAT_REF", false);
        Laboratorio laboratorio = new Laboratorio(1L, "LAB_REF", "0000000000001", null, null);
        Producto producto = new Producto(1L, categoria, laboratorio, "COD_REF", "PROD_REF", "MED", BigDecimal.ONE, true);
        InventarioLote lote = new InventarioLote(dto.getIdLote(), farmacia, producto, "LOTE_REF", LocalDate.now().plusDays(30), 1, 1);
        Rol rol = new Rol(1L, "ROL_REF", "Ref");
        Usuario usuario = new Usuario(dto.getIdUsuario(), rol, farmacia, "USER_REF", "ref@mail.com", "123", true, LocalDateTime.now());
        return new MovimientoInventario(null, lote, usuario, dto.getTipoMovimiento(),
                dto.getCantidad(), LocalDateTime.now(), dto.getObservacion());
    }

    MovimientoInventarioResponseDTO toResponseDto(MovimientoInventario movimiento);
}