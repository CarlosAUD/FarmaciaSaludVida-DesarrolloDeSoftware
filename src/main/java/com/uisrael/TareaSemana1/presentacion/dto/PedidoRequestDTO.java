package com.uisrael.TareaSemana1.presentacion.dto;

import java.util.List;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PedidoRequestDTO {
    @NotNull
    private Long idCliente;

    @NotNull
    private Long idFarmaciaOrigen;

    @NotNull
    private Long idUsuarioVende;

    @NotBlank
    private String canalVenta;

    private String estadoPedido = "CREADO";

    @NotNull
    private List<DetallePedidoRequestDTO> detalles;
}