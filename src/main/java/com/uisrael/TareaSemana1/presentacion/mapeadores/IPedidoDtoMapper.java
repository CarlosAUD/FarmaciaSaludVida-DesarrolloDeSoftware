package com.uisrael.TareaSemana1.presentacion.mapeadores;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import org.mapstruct.Mapper;
import com.uisrael.TareaSemana1.dominio.entidades.*;
import com.uisrael.TareaSemana1.presentacion.dto.PedidoRequestDTO;
import com.uisrael.TareaSemana1.presentacion.dto.PedidoResponseDTO;

@Mapper(componentModel = "spring", uses = {IClienteDtoMapper.class, IFarmaciaDtoMapper.class, IUsuarioDtoMapper.class, IDetallePedidoDtoMapper.class})
public interface IPedidoDtoMapper {
    default Pedido toDomain(PedidoRequestDTO dto) {
        if (dto == null) return null;
        Cliente cliente = new Cliente(dto.getIdCliente(), "0000000000", "CLI_REF", "NATURAL", "REGULAR", "000", null, "DIR", "ZONA");
        Farmacia farmacia = new Farmacia(dto.getIdFarmaciaOrigen(), "FARM_REF", "ZONA", "DIR", "000", true);
        Rol rol = new Rol(1L, "ROL_REF", "Ref");
        Usuario usuario = new Usuario(dto.getIdUsuarioVende(), rol, farmacia, "USER_REF", "ref@mail.com", "123", true, LocalDateTime.now());
        Categoria categoria = new Categoria(1L, "CAT_REF", false);
        Laboratorio laboratorio = new Laboratorio(1L, "LAB_REF", "0000000000001", null, null);
        Producto producto = new Producto(1L, categoria, laboratorio, "COD_REF", "PROD_REF", "MED", BigDecimal.ONE, true);

        List<DetallePedido> detalles = dto.getDetalles().stream().map(d -> {
            InventarioLote lote = new InventarioLote(d.getIdLote(), farmacia, producto, "LOTE_REF", LocalDate.now().plusDays(30), 1, 1);
            return new DetallePedido(null, lote, d.getCantidad(), d.getPrecioUnitario());
        }).toList();

        return new Pedido(null, cliente, farmacia, usuario, dto.getCanalVenta(),
                dto.getEstadoPedido(), LocalDateTime.now(), BigDecimal.ZERO, detalles);
    }

    PedidoResponseDTO toResponseDto(Pedido pedido);
}