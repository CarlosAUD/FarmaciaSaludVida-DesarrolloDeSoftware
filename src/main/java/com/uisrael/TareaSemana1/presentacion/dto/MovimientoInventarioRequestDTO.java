package com.uisrael.TareaSemana1.presentacion.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class MovimientoInventarioRequestDTO {
    @NotNull
    private Long idLote;

    @NotNull
    private Long idUsuario;

    @NotBlank
    private String tipoMovimiento;

    private int cantidad;
    private String observacion;
}