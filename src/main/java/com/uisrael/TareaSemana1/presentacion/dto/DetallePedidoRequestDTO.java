package com.uisrael.TareaSemana1.presentacion.dto;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DetallePedidoRequestDTO {
    @NotNull
    private Long idLote;

    private int cantidad;

    @NotNull
    private BigDecimal precioUnitario;
}