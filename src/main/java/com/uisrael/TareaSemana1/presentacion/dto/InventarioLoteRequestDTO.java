package com.uisrael.TareaSemana1.presentacion.dto;

import java.time.LocalDate;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class InventarioLoteRequestDTO {
    @NotNull
    private Long idFarmacia;

    @NotNull
    private Long idProducto;

    @NotBlank
    private String numeroLote;

    @NotNull
    private LocalDate fechaVencimiento;

    private int stockActual;
    private int stockMinimo;
}