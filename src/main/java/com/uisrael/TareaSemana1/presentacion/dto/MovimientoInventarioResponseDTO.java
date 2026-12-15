package com.uisrael.TareaSemana1.presentacion.dto;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class MovimientoInventarioResponseDTO {
    private Long idMovimiento;
    private InventarioLoteResponseDTO lote;
    private UsuarioResponseDTO usuario;
    private String tipoMovimiento;
    private int cantidad;
    private LocalDateTime fechaMovimiento;
    private String observacion;
}