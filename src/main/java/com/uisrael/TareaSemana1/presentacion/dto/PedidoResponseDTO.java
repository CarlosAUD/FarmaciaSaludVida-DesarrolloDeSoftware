package com.uisrael.TareaSemana1.presentacion.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import lombok.Data;

@Data
public class PedidoResponseDTO {
    private Long idPedido;
    private ClienteResponseDTO cliente;
    private FarmaciaResponseDTO farmaciaOrigen;
    private UsuarioResponseDTO usuarioVende;
    private String canalVenta;
    private String estadoPedido;
    private LocalDateTime fechaPedido;
    private BigDecimal total;
    private List<DetallePedidoResponseDTO> detalles;
}