package com.uisrael.TareaSemana1.presentacion.dto;

import java.math.BigDecimal;
import lombok.Data;

@Data
public class DetallePedidoResponseDTO {
    private Long idDetalle;
    private InventarioLoteResponseDTO lote;
    private int cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal subtotal;
}